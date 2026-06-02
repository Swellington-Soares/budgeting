package dev.swell.budgeting.infrastructure.peristence.entity;

import dev.swell.budgeting.domain.Category;
import dev.swell.budgeting.domain.Transaction;
import dev.swell.budgeting.domain.TransactionId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity {

    @Id
    private UUID id;

    private String description;

    private long amount;

    private Category category;


    public static TransactionEntity from(Transaction transaction) {
        return new TransactionEntity(
                transaction.getId().id(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getCategory()
        );
    }

    public Transaction toDomain() {
        return new Transaction(
                new TransactionId(id),
                description,
                amount,
                category
        );
    }
}
