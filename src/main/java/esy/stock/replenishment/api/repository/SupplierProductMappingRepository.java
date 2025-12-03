package esy.stock.replenishment.api.repository;

import esy.stock.replenishment.api.model.entity.SupplierProductMappingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//todo move this SupplierProductMapping classes to Supplier MS
public interface SupplierProductMappingRepository extends JpaRepository<SupplierProductMappingEntity, Long> {
    Optional<SupplierProductMappingEntity> findBySupplierIdAndSupplierProductCode(long supplierId, String supplierProductCode);
}
