package esy.stock.replenishment.api.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "SUPPLIER_PRODUCTS_MAPPING")
public class SupplierProductMappingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long supplierId;

    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private String supplierProductCode;

    @Column(nullable = false)
    private String supplierProductName;

    @Column(nullable = false)
    private String sku;

}
