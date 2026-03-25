
@Repository
public interface IDroneEventRepository extends JpaRepository<DroneEvent, Long>{
    DroneEvent findFirstByDeliveryIdDesc(Long deliveryId);
}
