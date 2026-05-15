package com.utec.rideshare.vehicle.service;

import com.utec.rideshare.vehicle.domain.Space;
import com.utec.rideshare.vehicle.domain.SpaceStatus;
import com.utec.rideshare.vehicle.domain.SpaceType;
import com.utec.rideshare.vehicle.dto.CreateSpaceRequest;
import com.utec.rideshare.vehicle.dto.SpaceResponse;
import com.utec.rideshare.vehicle.repository.SpaceRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SpaceService {
    private final SpaceRepository spaceRepository;
    private final ModelMapper modelMapper;

    public SpaceService(SpaceRepository spaceRepository, ModelMapper modelMapper) {
        this.spaceRepository = spaceRepository;
        this.modelMapper = modelMapper;
    }

    public SpaceResponse create(CreateSpaceRequest request) {
        Space space = new Space(request.name(), request.location(), request.capacity(), request.type());
        return modelMapper.map(spaceRepository.save(space), SpaceResponse.class);
    }

    public Page<SpaceResponse> listAvailable(String type, Integer minCapacity, Pageable pageable) {
        SpaceType spaceType = parseType(type);
        Page<Space> spaces;
        if (spaceType != null && minCapacity != null) {
            spaces = spaceRepository.findByStatusAndTypeAndCapacityGreaterThanEqual(
                    SpaceStatus.AVAILABLE, spaceType, minCapacity, pageable);
        } else if (spaceType != null) {
            spaces = spaceRepository.findByStatusAndType(SpaceStatus.AVAILABLE, spaceType, pageable);
        } else if (minCapacity != null) {
            spaces = spaceRepository.findByStatusAndCapacityGreaterThanEqual(SpaceStatus.AVAILABLE, minCapacity, pageable);
        } else {
            spaces = spaceRepository.findByStatus(SpaceStatus.AVAILABLE, pageable);
        }
        return spaces.map(space -> modelMapper.map(space, SpaceResponse.class));
    }

    private SpaceType parseType(String type) {
        if (type == null || type.isBlank() || type.equalsIgnoreCase("all")) {
            return null;
        }
        return SpaceType.valueOf(type.toUpperCase());
    }
}
