package esy.stock.replenishment.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockReplenishmentOrderItem {
    private String supplierProductCode;
    private double quantityOrdered;
    private BigDecimal unitPrice;
}
