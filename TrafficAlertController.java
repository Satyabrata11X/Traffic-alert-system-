package com.SmartSatya.Traffic_Alert_System.controller;


import com.SmartSatya.Traffic_Alert_System.model.TrafficAlert;
import com.SmartSatya.Traffic_Alert_System.service.TrafficAlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class TrafficAlertController {

    @Autowired
    private TrafficAlertService service;


    @PostMapping
    public TrafficAlert addAlert(@RequestBody TrafficAlert alert) {
        return service.addAlert(alert);
    }


    @GetMapping
    public List<TrafficAlert> getAllAlerts() {
        return service.getAlerts();
    }


    @DeleteMapping("/{id}")
    public String deleteAlert(@PathVariable Long id) {
        service.deleteAlert(id);
        return "Alert deleted successfully";
    }
}



