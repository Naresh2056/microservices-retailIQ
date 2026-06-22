package org.example.entity;


import jakarta.persistence.*;

@Entity
@Table(name="location")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long locationId;

    @Column(name = "name")
    private String name;

    @Column(name = "type")
    private  String type;

    @Column(name = "region")
    private String region;

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Location() {
    }

    public Location(Long locationId, String name, String type, String region) {
        this.locationId = locationId;
        this.name = name;
        this.type = type;
        this.region = region;
    }
}
