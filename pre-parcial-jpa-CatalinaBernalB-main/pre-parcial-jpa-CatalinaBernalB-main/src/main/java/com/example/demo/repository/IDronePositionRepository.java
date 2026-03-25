package main.java.com.example.demo.repository;



public interface IDronePositionRepository extends JpaRepository<DronePosition, Long>{
    List<DronePosition> findByDrone_DroneCodeOrderByTimestampAsc(String droneCode);
}
