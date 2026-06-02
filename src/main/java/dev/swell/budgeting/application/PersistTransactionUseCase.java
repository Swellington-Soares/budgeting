package dev.swell.budgeting.application;

import dev.swell.budgeting.application.input.PersistTransactionInput;
import dev.swell.budgeting.application.output.TransactionOutput;
import dev.swell.budgeting.domain.Transaction;
import dev.swell.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;


@Service
public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "persist_transaction", description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(PersistTransactionInput input) {
        var transaction = transactionRepository.save(new Transaction(
                input.description(),
                input.amount(),
                input.category()));
        return TransactionOutput.from(transaction);

    }
}
