package edu.cit.fortaleza.dalechristian.campusequipmentloan.repository;

import edu.cit.fortaleza.dalechristian.campusequipmentloan.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
}