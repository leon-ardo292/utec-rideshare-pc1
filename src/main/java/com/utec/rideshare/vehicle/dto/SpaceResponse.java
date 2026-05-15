package com.utec.rideshare.vehicle.dto;

import com.utec.rideshare.vehicle.domain.SpaceStatus;
import com.utec.rideshare.vehicle.domain.SpaceType;

public class SpaceResponse {
    private Long id;
    private String name;
    private String location;
    private Integer capacity;
    private SpaceType type;
    private SpaceStatus status;

    public SpaceResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public SpaceType getType() {
        return type;
    }

    public void setType(SpaceType type) {
        this.type = type;
    }

    public SpaceStatus getStatus() {
        return status;
    }

    public void setStatus(SpaceStatus status) {
        this.status = status;
    }
}
