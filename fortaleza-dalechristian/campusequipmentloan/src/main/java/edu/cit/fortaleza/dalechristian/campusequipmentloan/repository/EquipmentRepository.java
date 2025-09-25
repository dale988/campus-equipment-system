package edu.cit.fortaleza.dalechristian.campusequipmentloan.repository;

import edu.cit.fortaleza.dalechristian.campusequipmentloan.entity.EquipmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentRepository extends JpaRepository<EquipmentEntity, Integer> {
    EquipmentEntity findByEquipmentName(String equipmentName);
}