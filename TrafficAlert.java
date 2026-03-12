package com.SmartSatya.Traffic_Alert_System.model;


import jakarta.persistence.*;

@Entity
@Table(name = "traffic_alerts")
public class TrafficAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;
    private String type;
    private String severity;
    private String message;

    public TrafficAlert() {}

    public TrafficAlert(String location, String type, String severity, String message) {
        this.location = location;
        this.type = type;
        this.severity = severity;
        this.message = message;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}