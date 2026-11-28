// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter;

import domain.model.Loan;
import domain.port.LoanRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class LoanRepositoryImpl implements LoanRepository {

    private final SpringDataLoanRepository springDataLoanRepository;

    public LoanRepositoryImpl(SpringDataLoanRepository springDataLoanRepository) {
        this.springDataLoanRepository = springDataLoanRepository;
    }

    @Override
    public Loan save(Loan loan) {
      throw new UnsupportedOperationException("TODO(reto): save");
    }

    @Override
    public Optional<Loan> findById(String id) {
      throw new UnsupportedOperationException("TODO(reto): findById");
    }

    @Override
    public void deleteById(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteById");
    }

    public List<Loan> findAll() {
      throw new UnsupportedOperationException("TODO(reto): findAll");
    }
}