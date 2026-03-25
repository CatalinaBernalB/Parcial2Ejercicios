package edu.co.icesi.examjpatemplate.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.co.icesi.examjpatemplate.entity.GeoPoint;

@Repository
public interface IGeopointRepository extends JpaRepository<GeoPoint, Integer>{
    List<GeoPoint> findByBusLicensePlateOrderByTimestampAsc(String licensePlate);
    GeoPoint findFirstByBusLicensePlateOrderByTimestampDesc(String licensePlate);
}
