package com.utec.rideshare.vehicle.dto;

import com.utec.rideshare.vehicle.domain.Space;
import com.utec.rideshare.vehicle.domain.SpaceStatus;
import com.utec.rideshare.vehicle.domain.SpaceType;

public record SpaceResponse(
        Long id,
        String name,
        String location,
        Integer capacity,
        SpaceType type,
        SpaceStatus status
) {
    public static SpaceResponse from(Space space) {
        return new SpaceResponse(
                space.getId(),
                space.getName(),
                space.getLocation(),
                space.getCapacity(),
                space.getType(),
                space.getStatus());
    }
}
