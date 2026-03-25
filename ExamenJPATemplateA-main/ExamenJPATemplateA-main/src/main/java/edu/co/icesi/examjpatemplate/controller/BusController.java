package edu.co.icesi.examjpatemplate.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.co.icesi.examjpatemplate.entity.Bus;
import edu.co.icesi.examjpatemplate.repository.IBusRepository;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/buses")
@RequiredArgsConstructor
public class BusController {
    private final IBusRepository busRepository;

    @GetMapping("/busesByRoute/{routeName}")
    public List<Bus> getBusesByRoute(@PathVariable String routeName){
        return busRepository.findByRouteRouteName(routeName);
    }
}
