package edu.co.icesi.examjpatemplate.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.co.icesi.examjpatemplate.entity.Bus;
import edu.co.icesi.examjpatemplate.entity.GeoPoint;
import edu.co.icesi.examjpatemplate.repository.IGeopointRepository;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/geopoints")
@RequiredArgsConstructor
public class GeoPointController {
    private final IGeopointRepository geopointRepository;

    @GetMapping("/geopointsByLicensePlate/{licensePlate}")
    public List<GeoPoint> getGeoPointsByLicensePlate(@PathVariable String licensePlate){
        return geopointRepository.findByBusLicensePlateOrderByTimestampAsc(licensePlate);
    }

    @GetMapping("/recentGeopoint/{licensePlate}")
    public GeoPoint getRecentGeoPoints(@PathVariable String licensePlate){
        return geopointRepository.findFirstByBusLicensePlateOrderByTimestampDesc(licensePlate);
    }
}
