// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.controller;

import application.LoanService;
import domain.model.Loan;
import domain.model.UpdateLoanRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanUpdateController {

    private final LoanService loanService;

    public LoanUpdateController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Loan> updateLoan(
            @PathVariable String id,
            @Valid @RequestBody UpdateLoanRequest request) {
              throw new UnsupportedOperationException("TODO(reto): PutMapping");
            }

    @ExceptionHandler(LoanService.LoanNotFoundException.class)
    public ResponseEntity<String> handleNotFound(LoanService.LoanNotFoundException e) {
      throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
      throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
    }
}