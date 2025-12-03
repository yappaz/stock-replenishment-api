package esy.stock.replenishment.api.repository;

import esy.stock.replenishment.api.model.entity.StockReplenishmentOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockReplenishmentOrderRepository extends JpaRepository<StockReplenishmentOrderEntity, Long> {
}
