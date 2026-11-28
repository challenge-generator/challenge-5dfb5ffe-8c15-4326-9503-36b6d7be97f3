package infrastructure.adapter;

import domain.model.Loan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataLoanRepository extends MongoRepository<Loan, String> {
}