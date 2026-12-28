package com.example.demo.dto;

import com.example.demo.common.ResourceStatus;
import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class ResourceUpdateRequest {

    @Size(max = 50)
    private String name;

    @Size(max = 255)
    private String description;

    @Size(max = 100)
    private String location;

    private ResourceStatus status;

    @Positive
    private Long capacity;

    @Size(max = 255)
    private String supplies;

    @Size(max = 100)
    private String modelName;

    @Size(max = 30)
    private String serialNumber;

    @AssertTrue(message = "해당 기능으로 삭제할 수 없습니다.")
    private boolean isNotDeleted(){
        return status != ResourceStatus.DELETED;
    }

}
