package com.example.demo.dto;

import com.example.demo.common.ResourceStatus;
import com.example.demo.common.Type;
import com.example.demo.domain.Resource;
import lombok.Getter;

@Getter
public class ResourceListItem {

    private final String name;
    private final Type type;
    private final String location;
    private final ResourceStatus status;

    public ResourceListItem(Resource r){
        this.name = r.getName();
        this.type = r.getType();
        this.location = r.getLocation();
        this.status = r.getStatus();
    }

}
