// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.controller;

import application.LoanService;
import domain.model.CreateLoanRequest;
import domain.model.Loan;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public ResponseEntity<Loan> createLoan(@Valid @RequestBody CreateLoanRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createLoan");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
      throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
    }
}