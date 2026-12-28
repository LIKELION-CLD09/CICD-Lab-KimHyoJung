package com.example.demo.domain;

import com.example.demo.common.ResourceStatus;
import com.example.demo.common.Type;
import com.example.demo.dto.ResourceUpdateRequest;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "resources")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Resource {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Type type;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false, length = 100)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ResourceStatus status;

    @Column
    private Long capacity;

    @Column
    private String supplies;

    @Column(length = 100)
    private String modelName;

    @Column(unique = true, length = 30)
    private String serialNumber;

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate(){ this.status = ResourceStatus.AVAILABLE; }

    public void update(ResourceUpdateRequest req){
        this.name = req.getName();
        this.description = req.getDescription();
        this.location = req.getLocation();
        this.status = req.getStatus();
    }

    public void roomUpdate(ResourceUpdateRequest req){
        update(req);
        this.capacity = req.getCapacity();
        this.supplies = req.getSupplies();
    }

    public void equipmentUpdate(ResourceUpdateRequest req){
        update(req);
        this.modelName = req.getModelName();
        this.serialNumber = req.getSerialNumber();
    }

    public void delete() {
        this.status = ResourceStatus.DELETED;
        this.serialNumber = null;
    }

    public void isUnvailable() { this.status = ResourceStatus.UNAVAILABLE; }
    public void isAvailable() { this.status = ResourceStatus.AVAILABLE; }

}
