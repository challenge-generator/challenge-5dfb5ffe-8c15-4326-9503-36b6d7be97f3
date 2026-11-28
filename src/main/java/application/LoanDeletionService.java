// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.port.LoanRepository;

public class LoanDeletionService {

    private final LoanRepository loanRepository;

    public LoanDeletionService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public void deleteLoan(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteLoan");
    }

    public static class LoanNotFoundException extends RuntimeException {
        public LoanNotFoundException(String message) {
            super(message);
        }
    }

    public static class AvailabilityException extends RuntimeException {
        public AvailabilityException(String message) {
            super(message);
        }
    }

    public static class PartitionToleranceException extends RuntimeException {
        public PartitionToleranceException(String message) {
            super(message);
        }
    }
}