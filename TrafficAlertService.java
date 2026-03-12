package com.SmartSatya.Traffic_Alert_System.service;

import com.SmartSatya.Traffic_Alert_System.model.TrafficAlert;
import com.SmartSatya.Traffic_Alert_System.repository.TrafficAlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrafficAlertService {

    private final TrafficAlertRepository repository;

    public TrafficAlertService(TrafficAlertRepository repository) {
        this.repository = repository;
    }

    public TrafficAlert addAlert(TrafficAlert alert) {
        return repository.save(alert);
    }

    public List<TrafficAlert> getAlerts() {
        return repository.findAll();
    }

    public void deleteAlert(Long id) {
        repository.deleteById(id);
    }
}