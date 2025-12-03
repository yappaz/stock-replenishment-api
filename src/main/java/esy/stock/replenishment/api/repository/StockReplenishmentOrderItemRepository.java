package esy.stock.replenishment.api.repository;

import esy.stock.replenishment.api.model.entity.StockReplenishmentOrderItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockReplenishmentOrderItemRepository extends JpaRepository<StockReplenishmentOrderItemEntity, Long> {
}
