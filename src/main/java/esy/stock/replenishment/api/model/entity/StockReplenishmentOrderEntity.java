package esy.stock.replenishment.api.model.entity;

import esy.stock.replenishment.api.enums.StockReplenishmentOrderStatus;
import esy.stock.replenishment.api.enums.StockReplenishmentPaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "STOCK_REPLENISHMENT_ORDER")
public class StockReplenishmentOrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long warehouseId;

    @Column(nullable = false)
    private Long supplierId;

    @Column(nullable = false)
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StockReplenishmentOrderStatus status;

    @Column(nullable = false)
    private double totalAmount;

    @Column(nullable = false)
    private String currency;

    @Column(nullable = false)
    private Instant expectedDeliveryDate;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private String createdBy;

    @Column(nullable = false)
    private Instant updatedAt;

    @Column(nullable = false)
    private String updatedBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StockReplenishmentPaymentStatus paymentStatus;


}
