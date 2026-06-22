package org.example.service;

import org.example.dto.LocationRequestDto;
import org.example.dto.LocationResponseDto;
import org.example.entity.Location;
import org.example.exception.LocationNotFoundException;
import org.example.repository.LocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LocationService {
    private final LocationRepository repository;

    public LocationService(LocationRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LocationResponseDto addLocation(LocationRequestDto dto){

        Location location = new Location( );
                location.setName(dto.getName());
                location.setType(dto.getType());
                location.setRegion(dto.getRegion());


    return mapToResponse(repository.save(location));

    }

    @Transactional
    public LocationResponseDto updateLocation(Long id , LocationRequestDto dto){

        Location location = repository.findById(id)
                .orElseThrow(() -> new LocationNotFoundException("Location Not Found Exception"+ id));

        location.setName(dto.getName());
        location.setRegion(dto.getRegion());
        location.setType(dto.getType());
        return  mapToResponse(repository.save(location));
    }

    @Transactional
    public LocationResponseDto locationById(Long id){
    Location location = repository.findById(id)
            .orElseThrow(() -> new LocationNotFoundException("Location Not Found Exception"+ id));

    return mapToResponse(location);


    }

    @Transactional
    public void delete(Long id){
        Location location = repository.findById(id)
                        .orElseThrow(() -> new LocationNotFoundException("Location Not Found" + id ));

        repository.deleteById(id);
    }

public List<LocationResponseDto> fetchAll(){
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
}



private LocationResponseDto mapToResponse(Location location){
LocationResponseDto dto = new LocationResponseDto();
dto.setLocationId(location.getLocationId());
dto.setName(location.getName());
dto.setRegion(location.getRegion());
dto.setType(location.getType());
return dto;
}
}
