package esy.stock.replenishment.api.model.response;

import esy.stock.replenishment.api.model.StockReplenishmentOrderItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockReplenishmentOrderResponse {
    private List<StockReplenishmentOrderItem> incompletedOrderItems = new ArrayList<>();
    private String message;
}
