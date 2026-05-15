package com.utec.rideshare.coordinate.service;

import com.utec.rideshare.coordinate.domain.Coordinate;
import com.utec.rideshare.coordinate.dto.CoordinateRequest;
import com.utec.rideshare.coordinate.dto.CoordinateResponse;
import com.utec.rideshare.coordinate.repository.CoordinateRepository;
import com.utec.rideshare.exception.ResourceNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CoordinateService {
    private final CoordinateRepository coordinateRepository;
    private final ModelMapper modelMapper;

    public CoordinateService(CoordinateRepository coordinateRepository, ModelMapper modelMapper) {
        this.coordinateRepository = coordinateRepository;
        this.modelMapper = modelMapper;
    }

    public CoordinateResponse create(CoordinateRequest request) {
        Coordinate coordinate = new Coordinate(request.latitude(), request.longitude(), request.address());
        return modelMapper.map(coordinateRepository.save(coordinate), CoordinateResponse.class);
    }

    public Page<CoordinateResponse> list(Pageable pageable) {
        return coordinateRepository.findAll(pageable)
                .map(coordinate -> modelMapper.map(coordinate, CoordinateResponse.class));
    }

    public CoordinateResponse findById(Long id) {
        return coordinateRepository.findById(id)
                .map(coordinate -> modelMapper.map(coordinate, CoordinateResponse.class))
                .orElseThrow(() -> new ResourceNotFoundException("Coordinate not found"));
    }
}
