package dev.swell.budgeting.infrastructure.http.request;

import dev.swell.budgeting.application.input.PersistTransactionInput;
import dev.swell.budgeting.domain.Category;

public record TransactionRequest(
        String description,
        Category category,
        long amount
) {
    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(
                description,
                amount,
                category
        );
    }
}
