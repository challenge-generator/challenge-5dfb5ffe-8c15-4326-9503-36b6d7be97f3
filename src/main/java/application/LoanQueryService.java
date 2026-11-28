// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.model.Loan;
import domain.port.LoanRepository;
import java.util.List;

public class LoanQueryService {

    private final LoanRepository loanRepository;

    public LoanQueryService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public Loan getLoan(String id) {
      throw new UnsupportedOperationException("TODO(reto): getLoan");
    }

    public List<Loan> getAllLoans() {
      throw new UnsupportedOperationException("TODO(reto): getAllLoans");
    }

    public static class LoanNotFoundException extends RuntimeException {
        public LoanNotFoundException(String message) {
            super(message);
        }
    }
}