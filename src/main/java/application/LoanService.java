// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.model.CreateLoanRequest;
import domain.model.Loan;
import domain.model.UpdateLoanRequest;
import domain.port.LoanRepository;
import jakarta.validation.Valid;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class LoanService {

    private final LoanRepository loanRepository;

    public LoanService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public Loan createLoan(@Valid CreateLoanRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createLoan");
    }

    public Loan updateLoan(String id, @Valid UpdateLoanRequest request) {
      throw new UnsupportedOperationException("TODO(reto): updateLoan");
    }

    public void deleteLoan(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteLoan");
    }

    public static class LoanNotFoundException extends RuntimeException {
        public LoanNotFoundException(String message) {
            super(message);
        }
    }
}