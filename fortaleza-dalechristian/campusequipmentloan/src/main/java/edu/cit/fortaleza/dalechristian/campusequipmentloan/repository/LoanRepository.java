package edu.cit.fortaleza.dalechristian.campusequipmentloan.repository;

import edu.cit.fortaleza.dalechristian.campusequipmentloan.entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<LoanEntity, Integer> {
}