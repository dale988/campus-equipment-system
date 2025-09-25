package edu.cit.fortaleza.dalechristian.campusequipmentloan.controller;

import edu.cit.fortaleza.dalechristian.campusequipmentloan.entity.EquipmentEntity;
import edu.cit.fortaleza.dalechristian.campusequipmentloan.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipment/api")
public class EquipmentController {

    @Autowired
    EquipmentService eserv;

    public EquipmentController() {
    }

    // Get all equipment
    @GetMapping("/getAllEquipment")
    public List<EquipmentEntity> getAllEquipment() {
        return eserv.getAllEquipment();
    }

    // Get equipment by name
    @GetMapping("/getEquipmentName")
    public ResponseEntity<?> getEquipmentByName(@PathVariable String Name) {
        try {
            EquipmentEntity equipment = eserv.getEquipmentByName(Name);
            return ResponseEntity.ok(equipment);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    @PostMapping("/postNewEquipment")
    public EquipmentEntity postEquipment(@RequestBody EquipmentEntity equipment) {
        return eserv.postEquipment(equipment);
    }

    @PutMapping("/putEquipmentId")
    public ResponseEntity<?> updateEquipment(@PathVariable int EquipmentId, @RequestBody EquipmentEntity newDetails) {
        try {
            EquipmentEntity updated = eserv.putEquipment(EquipmentId, newDetails);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // Delete equipment by id
    @DeleteMapping("/deleteAdmin/{equipmentId}")
    public String deleteEquipment(@PathVariable int equipmentId) {
        return eserv.deleteEquipment(equipmentId);
    }
}