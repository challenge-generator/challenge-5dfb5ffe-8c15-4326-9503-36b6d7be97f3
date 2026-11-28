package domain.model;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateLoanRequest(
    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    BigDecimal amount,

    @NotNull(message = "Interest rate cannot be null")
    @PositiveOrZero(message = "Interest rate must be zero or positive")
    BigDecimal interestRate,

    @NotNull(message = "Due date cannot be null")
    @FutureOrPresent(message = "Due date must be in the present or future")
    LocalDate dueDate
) {
    public Loan toLoan(String id) {
        return new Loan(
            id,
            this.amount,
            this.interestRate,
            this.dueDate,
            Loan.LoanStatus.PENDING
        );
    }
}