package esy.stock.replenishment.api.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "STOCK_REPLENISHMENT_ORDER_ITEM")
public class StockReplenishmentOrderItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private StockReplenishmentOrderEntity order;

    @ManyToOne
    private SupplierProductMappingEntity supplierProduct;

    @Column
    private double quantityOrdered;

    @Column
    private BigDecimal unitPrice;

    @Column
    private BigDecimal subtotal;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private String createdBy;

    @Column(nullable = false)
    private Instant updatedAt;

    @Column(nullable = false)
    private String updatedBy;

}
