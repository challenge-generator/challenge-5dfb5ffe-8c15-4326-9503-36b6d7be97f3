package domain.model;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public record Loan(
    @NotNull(message = "Loan ID cannot be null")
    String id,

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    BigDecimal amount,

    @NotNull(message = "Interest rate cannot be null")
    @PositiveOrZero(message = "Interest rate must be zero or positive")
    BigDecimal interestRate,

    @NotNull(message = "Due date cannot be null")
    @FutureOrPresent(message = "Due date must be in the present or future")
    LocalDate dueDate,

    @NotNull(message = "Status cannot be null")
    LoanStatus status
) {
    public enum LoanStatus {
        PENDING,
        APPROVED,
        REJECTED,
        PAID,
        DEFAULTED
    }

    public Loan {
        Objects.requireNonNull(id, "Loan ID cannot be null");
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(interestRate, "Interest rate cannot be null");
        Objects.requireNonNull(dueDate, "Due date cannot be null");
        Objects.requireNonNull(status, "Status cannot be null");
    }

    public Loan withId(String newId) {
        return new Loan(newId, this.amount, this.interestRate, this.dueDate, this.status);
    }

    public Loan withAmount(BigDecimal newAmount) {
        return new Loan(this.id, newAmount, this.interestRate, this.dueDate, this.status);
    }

    public Loan withInterestRate(BigDecimal newInterestRate) {
        return new Loan(this.id, this.amount, newInterestRate, this.dueDate, this.status);
    }

    public Loan withDueDate(LocalDate newDueDate) {
        return new Loan(this.id, this.amount, this.interestRate, newDueDate, this.status);
    }

    public Loan withStatus(LoanStatus newStatus) {
        return new Loan(this.id, this.amount, this.interestRate, this.dueDate, newStatus);
    }
}