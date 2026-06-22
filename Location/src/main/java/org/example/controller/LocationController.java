package org.example.controller;

import org.example.dto.LocationRequestDto;
import org.example.dto.LocationResponseDto;
import org.example.service.LocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/location/api")
public class LocationController {

    private final LocationService service;

    public LocationController(LocationService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public ResponseEntity<LocationResponseDto> add (@RequestBody LocationRequestDto dto){

        return ResponseEntity.status(201).body(service.addLocation(dto));
    }


    @PutMapping("/update/{id}")
    public  ResponseEntity<LocationResponseDto> update( @PathVariable Long id, @RequestBody LocationRequestDto dto){
        return ResponseEntity.ok(service.updateLocation(id , dto));
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<LocationResponseDto> locationById(@PathVariable Long id){
        return ResponseEntity.ok(service.locationById(id));

    }

    @DeleteMapping("/delete/{id}")
    public  ResponseEntity<String> delete(@PathVariable Long id){
        service.delete(id);
         return ResponseEntity.ok("Location deleted successfully");

    }
    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> exists(@PathVariable Long id) {
        try {
            service.locationById(id);
            return ResponseEntity.ok(true);
        } catch (Exception e) {
            return ResponseEntity.ok(false);
        }
    }

    @GetMapping("/fetchAll")
    public  ResponseEntity<List<LocationResponseDto>> fetchAll(){
        return ResponseEntity.ok(service.fetchAll());
    }



}
