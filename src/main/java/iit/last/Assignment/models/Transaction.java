package iit.last.Assignment.models;

import iit.last.Assignment.TransactionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @SequenceGenerator(name = "transaction_seq", sequenceName = "transaction_sequence", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "transaction_seq")
    private Long id;

    @Min(value = 0, message = "Amount must be positive")
    @NotNull(message = "Amount is required!")
    private Double amount;

    @NotNull(message = "Description is required!")
    private String description;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Transaction Type is required!")
    private TransactionType type;

    @NotNull(message = "Category is required!")
    private String category;


    private LocalDate transactionDate;


    public Transaction() {
        this.transactionDate = LocalDate.now();
    }


    public Transaction(Long id, Double amount, String description, TransactionType type, String category) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.type = type;
        this.category = category;
        this.transactionDate = LocalDate.now();
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;

    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

}