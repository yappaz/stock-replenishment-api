package esy.stock.replenishment.api.enums;

public enum StockReplenishmentOrderStatus {
    DRAFT, //when stock replenishment order is created but not finished
    ORDERED,     // When stock replenishment order is created
    PARTIALLY_DELIVERED,
    DELIVERED,
    CANCELED
}
