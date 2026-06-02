package dev.swell.budgeting.application.output;

import dev.swell.budgeting.domain.Category;
import dev.swell.budgeting.domain.Transaction;
import dev.swell.budgeting.domain.TransactionId;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record TransactionOutput(String id,
                                String description,
                                double amount,
                                Category category) {

    public static TransactionOutput from(Transaction transaction) {
        return new TransactionOutput(
                transaction.getId().toString(),
                transaction.getDescription(),
                BigDecimal.valueOf( transaction.getAmount()).setScale(2, RoundingMode.HALF_UP).doubleValue(),
                transaction.getCategory()
        );
    }
}
