package com.example.demo.service;

import com.example.demo.common.ResourceStatus;
import com.example.demo.common.Role;
import com.example.demo.common.Type;
import com.example.demo.common.exception.DuplicationException;
import com.example.demo.common.exception.NoAuthorityException;
import com.example.demo.common.exception.NotFoundException;
import com.example.demo.domain.Resource;
import com.example.demo.domain.User;
import com.example.demo.dto.*;
import com.example.demo.repository.ResourceRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ResourceService {

    private final UserRepository userRepository;
    private final ResourceRepository resourceRepository;

    // 자원 상세 조회
    @Transactional
    public ResourceResponse getResourceInfo(Long resourceId){

        Resource resource = checkResource(resourceId);

        return new ResourceResponse(resource);

    }

    // 자원 목록 조회
    @Transactional
    public PageResponse<ResourceListItem> getResourceList(Pageable pageable){

        Page<Resource> page = resourceRepository.findByStatusNot(ResourceStatus.DELETED, pageable);

        return new PageResponse<>(page.map(ResourceListItem::new));

    }

    // 자원 등록
    @Transactional
    public Long createResource(String email, ResourceRequest req){

        checkAuthority(email);
        if(req.getType() == Type.EQUIPMENT) checkSerialNumber(req.getSerialNumber(), null);

        Resource resource = Resource.builder()
                .name(req.getName())
                .type(req.getType())
                .description(req.getDescription())
                .location(req.getLocation())
                .capacity(req.getType() == Type.ROOM ? req.getCapacity() : null)
                .supplies(req.getType() == Type.ROOM ? req.getSupplies() : null)
                .modelName(req.getType() == Type.EQUIPMENT ? req.getModelName() : null)
                .serialNumber(req.getType() == Type.EQUIPMENT ? req.getSerialNumber() : null)
                .build();

        return resourceRepository.save(resource).getId();

    }

    // 자원 수정
    @Transactional
    public void updateResource(String email, Long resourceId, ResourceUpdateRequest req){

        checkAuthority(email);
        Resource resource = checkResource(resourceId);

        if(resource.getType() == Type.ROOM) resource.roomUpdate(req);
        else if(resource.getType() == Type.EQUIPMENT){
            checkSerialNumber(req.getSerialNumber(), resourceId);
            resource.equipmentUpdate(req);
        }

    }

    // 자원 삭제
    @Transactional
    public void deleteResource(String email, Long resourceId){

        checkAuthority(email);
        Resource resource = checkResource(resourceId);

        resource.delete();

    }

    // ----------------------- Validate -----------------------

    // 자원 유무 확인
    private Resource checkResource(Long id){

        Resource resource = resourceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("자원을 찾을 수 없습니다."));
        if(resource.getStatus() == ResourceStatus.DELETED) throw new NotFoundException("현재 제거된 자원입니다.");

        return resource;

    }

    // 자원 권한 검증
    private void checkAuthority(String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("계정을 찾을 수 없습니다."));

        if(user.getRole() != Role.ADMIN) throw new NoAuthorityException("해당 기능을 사용할 권한이 없습니다.");

    }

    // 시리얼 번호 중복 검증
    private void checkSerialNumber(String serialNumber, Long id){

        if(serialNumber == null) return;

        if(id == null
                ? resourceRepository.existsBySerialNumber(serialNumber)
                : resourceRepository.existsBySerialNumberAndIdNot(serialNumber, id))
            throw new DuplicationException("이미 사용 중인 시리얼 번호입니다.");

    }

}
