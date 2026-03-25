package main.java.com.example.demo.controller;

import main.java.com.example.demo.repository.IDeliveryRepository;

@RestController
@RequestMapping("/deliveries")
@RequiredArgsConstructor
public class DeliveryController {
    private final IDeliveryRepository deliveryRepository;

    @GetMapping("/droneByCode/{droneCode}")
    public List<Delivery> getDeliveriesByCode(@PathVariable String droneCode){
        return deliveryRepository.findByDrone_DroneCode(droneCode);
    }
}
