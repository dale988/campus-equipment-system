package edu.cit.fortaleza.dalechristian.campusequipmentloan.service;

import edu.cit.fortaleza.dalechristian.campusequipmentloan.entity.LoanEntity;
import edu.cit.fortaleza.dalechristian.campusequipmentloan.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;

    public List<LoanEntity> getAllLoans() {
        return loanRepository.findAll();
    }

    public Optional<LoanEntity> getLoanById(int id) {
        return loanRepository.findById(id);
    }

    public LoanEntity saveLoan(LoanEntity loan) {
        return loanRepository.save(loan);
    }

    public void deleteLoan(int id) {
        loanRepository.deleteById(id);
    }
}