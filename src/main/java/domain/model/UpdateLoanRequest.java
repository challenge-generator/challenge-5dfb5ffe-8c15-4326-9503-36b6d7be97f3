package domain.model;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public record UpdateLoanRequest(
    Optional<@Positive(message = "Amount must be positive") BigDecimal> amount,
    Optional<@PositiveOrZero(message = "Interest rate must be zero or positive") BigDecimal> interestRate,
    Optional<@FutureOrPresent(message = "Due date must be in the present or future") LocalDate> dueDate,
    Optional<Loan.LoanStatus> status
) {
    public Loan applyTo(Loan existingLoan) {
        return new Loan(
            existingLoan.id(),
            amount.orElse(existingLoan.amount()),
            interestRate.orElse(existingLoan.interestRate()),
            dueDate.orElse(existingLoan.dueDate()),
            status.orElse(existingLoan.status())
        );
    }
}