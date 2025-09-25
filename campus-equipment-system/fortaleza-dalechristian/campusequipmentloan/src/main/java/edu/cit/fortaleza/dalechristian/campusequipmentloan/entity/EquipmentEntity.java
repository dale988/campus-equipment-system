package edu.cit.fortaleza.dalechristian.campusequipmentloan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class EquipmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int EquipmentId;
    private String name;
    private String type;
    private int serialNumber;
    private String availability;

    public EquipmentEntity() {
        this.EquipmentId = EquipmentId;
        this.name = name;
        this.type = type;
        this.serialNumber = serialNumber;
        this.availability = availability;
    }

    public int getEquipmentId() {
        return EquipmentId;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getSerialNumber() {
        return serialNumber;
    }

    public String getAvailability() {
        return availability;
    }

    public void setEquipmentId(int EquipmentId) {
        this.EquipmentId = EquipmentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }

    public void setAvailability(String Availability) {
        this.availability = availability;
    }
}