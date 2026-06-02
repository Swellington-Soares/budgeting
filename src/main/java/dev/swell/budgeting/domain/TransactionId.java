package dev.swell.budgeting.domain;

import org.jspecify.annotations.NonNull;
import java.util.UUID;

public record TransactionId(UUID id) {

    public TransactionId {
        if (id == null) {
            throw new RuntimeException("Transaction id cannot be null");
        }
    }

    public TransactionId() {
        this(UUID.randomUUID());
    }

    @Override
    public @NonNull String toString() {
        return id.toString();
    }
}
