package dev.swell.budgeting.infrastructure.http.response;

import dev.swell.budgeting.application.output.TransactionOutput;
import dev.swell.budgeting.domain.Category;

public record TransactionResponse(
        String id,
        String description,
        double amount,
        Category category
) {

    public static TransactionResponse from(TransactionOutput output) {
        return new TransactionResponse(
                output.id(),
                output.description(),
                output.amount(),
                output.category()
        );
    }
}
