package esy.stock.replenishment.api.model.request;

import esy.stock.replenishment.api.model.StockReplenishmentOrderItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockReplenishmentOrderRequest {
    private long warehouseId;
    private long supplierId;
    private double totalAmount;
    private String currency;
    private Instant expectedDeliveryDate;
    private List<StockReplenishmentOrderItem> items;
}
