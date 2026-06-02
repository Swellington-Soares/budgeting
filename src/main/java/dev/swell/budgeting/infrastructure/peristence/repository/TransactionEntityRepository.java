package dev.swell.budgeting.infrastructure.peristence.repository;

import dev.swell.budgeting.domain.Category;
import dev.swell.budgeting.infrastructure.peristence.entity.TransactionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface TransactionEntityRepository extends CrudRepository<TransactionEntity, UUID> {

    List<TransactionEntity> findAllByCategory(Category category);
}
