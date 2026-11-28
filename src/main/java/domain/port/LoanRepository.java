package domain.port;

import domain.model.Loan;
import java.util.Optional;

public interface LoanRepository {
    Loan save(Loan loan);
    Optional<Loan> findById(String id);
    void deleteById(String id);
}