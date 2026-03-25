package main.java.com.example.demo.controller;

import main.java.com.example.demo.repository.IDeliveryRepository;

@RestController
@RequestMapping("/dronePositions")
@RequiredArgsConstructor
public class DronePositionController {
    private final IDronePositionRepository dronePositionRepository;

    @GetMapping("/dronePositionByCode/{droneCode}")
    public List<DronePosition> getDronePositionsByCode(@PathVariable String droneCode){
        return dronePositionRepository.findByDrone_DroneCodeOrderByTimestampAsc(droneCode);
    }
}
