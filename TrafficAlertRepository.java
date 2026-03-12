package com.SmartSatya.Traffic_Alert_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.SmartSatya.Traffic_Alert_System.model.TrafficAlert;

public interface TrafficAlertRepository extends JpaRepository<TrafficAlert, Long> {
}


