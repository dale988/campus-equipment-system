package edu.cit.fortaleza.dalechristian.campusequipmentloan.controller;

import edu.cit.fortaleza.dalechristian.campusequipmentloan.entity.LoanEntity;
import edu.cit.fortaleza.dalechristian.campusequipmentloan.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @GetMapping
    public List<LoanEntity> getAllLoans() {
        return loanService.getAllLoans();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanEntity> getLoanById(@PathVariable int id) {
        return loanService.getLoanById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public LoanEntity createLoan(@RequestBody LoanEntity loan) {
        return loanService.saveLoan(loan);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoanEntity> updateLoan(@PathVariable int id, @RequestBody LoanEntity loanDetails) {
        return loanService.getLoanById(id)
                .map(loan -> {
                    loan.setEquipment(loanDetails.getEquipment());
                    loan.setStudent(loanDetails.getStudent());
                    loan.setStartDate(loanDetails.getStartDate());
                    loan.setDueDate(loanDetails.getDueDate());
                    loan.setReturnDate(loanDetails.getReturnDate());
                    loan.setStatus(loanDetails.getStatus());
                    LoanEntity updatedLoan = loanService.saveLoan(loan);
                    return ResponseEntity.ok(updatedLoan);
                }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable int id) {
        if (loanService.getLoanById(id).isPresent()) {
            loanService.deleteLoan(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
