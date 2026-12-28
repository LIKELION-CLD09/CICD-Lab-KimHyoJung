package com.example.demo.dto;

import com.example.demo.common.Type;
import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class ResourceRequest {

    @NotBlank @Size(max = 50)
    private String name;

    @NotNull
    private Type type;

    @Size(max = 255)
    private String description;

    @NotBlank @Size(max = 100)
    private String location;

    @Positive
    private Long capacity;

    @Size(max = 255)
    private String supplies;

    @Size(max = 100)
    private String modelName;

    @Size(max = 30)
    private String serialNumber;

    @AssertTrue(message = "회의실은 수용 인원이 필요합니다.")
    private boolean isRoomValid(){
        return type != Type.ROOM || capacity != null;
    }

    @AssertTrue(message = "장비는 모델명과 관리 번호가 필요합니다.")
    private boolean isEquipmentValid(){
        return type != Type.EQUIPMENT
                || ((modelName != null && !modelName.isBlank())
                && (serialNumber != null && !serialNumber.isBlank()));
    }

}
