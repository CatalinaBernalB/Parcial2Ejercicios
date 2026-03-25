package main.java.com.example.demo.repository;

@Repository
public interface IDeliveryRepository extends JpaRepository<Delivery, Long> {
    List<Delivery> findByDrone_DroneCode(String droneCode);
}
