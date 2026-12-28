package com.example.demo.dto;

import com.example.demo.common.ResourceStatus;
import com.example.demo.common.Type;
import com.example.demo.domain.Resource;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;

@Getter
@JsonPropertyOrder({"id", "name", "type", "description", "location", "status",
                    "capacity", "supplies", "modelName", "serialNumber"})
public class ResourceResponse {

    private final Long id;
    private final String name;
    private final Type type;
    private final String description;
    private final String location;
    private final ResourceStatus status;
    private final Long capacity;
    private final String supplies;
    private final String modelName;
    private final String serialNumber;

    public ResourceResponse(Resource r){
        boolean isRoom = r.getType() == Type.ROOM;
        this.id = r.getId();
        this.name = r.getName();
        this.type = r.getType();
        this.description = r.getDescription();
        this.location = r.getLocation();
        this.status = r.getStatus();
        this.capacity = isRoom ? r.getCapacity() : null;
        this.supplies = isRoom ? r.getSupplies() : null;
        this.modelName = isRoom ? null : r.getModelName();
        this.serialNumber = isRoom ? null : r.getSerialNumber();
    }

}
