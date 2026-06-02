package dev.swell.budgeting.application.input;

import dev.swell.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

public record PersistTransactionInput(
        @ToolParam(description = "Descrição do gasto") String description,
        @ToolParam(description = "Valor do gasto em centavos") long amount,
        @ToolParam(description = "Categoria da Transação") Category category
) {
}
