package esy.stock.replenishment.api.service;

import esy.stock.replenishment.api.enums.StockReplenishmentOrderStatus;
import esy.stock.replenishment.api.enums.StockReplenishmentPaymentStatus;
import esy.stock.replenishment.api.model.StockReplenishmentOrderItem;
import esy.stock.replenishment.api.model.entity.StockReplenishmentOrderEntity;
import esy.stock.replenishment.api.model.entity.StockReplenishmentOrderItemEntity;
import esy.stock.replenishment.api.model.entity.SupplierProductMappingEntity;
import esy.stock.replenishment.api.model.request.StockReplenishmentOrderRequest;
import esy.stock.replenishment.api.model.response.StockReplenishmentOrderResponse;
import esy.stock.replenishment.api.repository.StockReplenishmentOrderItemRepository;
import esy.stock.replenishment.api.repository.StockReplenishmentOrderRepository;
import esy.stock.replenishment.api.repository.SupplierProductMappingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class StockReplenishmentService {

    private final StockReplenishmentOrderRepository stockReplenishmentOrderRepository;
    private final SupplierProductMappingRepository supplierProductMappingRepository;
    private final StockReplenishmentOrderItemRepository stockReplenishmentOrderItemRepository;


    private static final String DEFAULT_CURRENCY = "BGN";

    public StockReplenishmentOrderResponse createStockReplenishmentOrder(StockReplenishmentOrderRequest orderRequest) {
        validateStockReplenishmentOrderRequest(orderRequest);
        Instant now = Instant.now();
        StockReplenishmentOrderResponse response = new StockReplenishmentOrderResponse();
        StockReplenishmentOrderEntity orderEntity = getStockReplenishmentOrderEntity(orderRequest, now);
        orderEntity.setPaymentStatus(StockReplenishmentPaymentStatus.PENDING);
        List<StockReplenishmentOrderItemEntity> orderItemEntities = new ArrayList<>();
        if (orderRequest.getItems() != null && !orderRequest.getItems().isEmpty()) {
            //for each item calculate total
            for (StockReplenishmentOrderItem orderItem : orderRequest.getItems()) {
                if (orderItem == null) {
                    log.warn("");
                    continue;
                }
                Optional<SupplierProductMappingEntity> supplierProductMapping
                        = supplierProductMappingRepository.findBySupplierIdAndSupplierProductCode(orderRequest.getSupplierId(), orderItem.getSupplierProductCode());
                if (supplierProductMapping.isEmpty()) {
                    log.warn("Not found supplier product mapping. Add first the mapping");
                    response.getIncompletedOrderItems().add(orderItem);
                    response.setMessage("Unsupported supplier product mapping.");
                    continue;
                }
                StockReplenishmentOrderItemEntity orderItemEntity = new StockReplenishmentOrderItemEntity();
                orderItemEntity.setSupplierProduct(supplierProductMapping.get());
                orderItemEntity.setOrder(orderEntity);
                orderItemEntity.setQuantityOrdered(orderItem.getQuantityOrdered());
                orderItemEntity.setUnitPrice(orderItem.getUnitPrice());
                orderItemEntity.setSubtotal(orderItem.getUnitPrice().multiply(BigDecimal.valueOf(orderItem.getQuantityOrdered())));
                orderItemEntity.setCreatedAt(now);
                orderItemEntity.setCreatedBy("admin user from token");
                orderItemEntity.setUpdatedAt(now);
                orderItemEntity.setUpdatedBy("admin user from token");
                orderItemEntities.add(orderItemEntity);
            }
        }
        stockReplenishmentOrderRepository.save(orderEntity);
        if (!orderItemEntities.isEmpty()) {
            stockReplenishmentOrderItemRepository.saveAll(orderItemEntities);
        }
        return response;
    }

    private StockReplenishmentOrderEntity getStockReplenishmentOrderEntity(StockReplenishmentOrderRequest orderRequest, Instant now) {
        StockReplenishmentOrderEntity orderEntity = new StockReplenishmentOrderEntity();
        orderEntity.setWarehouseId(orderRequest.getWarehouseId());
        orderEntity.setSupplierId(orderRequest.getSupplierId());
        orderEntity.setOrderNumber(createOrderNumber());
        orderEntity.setStatus(StockReplenishmentOrderStatus.DRAFT);
        orderEntity.setTotalAmount(0);
        orderEntity.setCurrency(DEFAULT_CURRENCY);
        orderEntity.setCreatedAt(now);
        orderEntity.setCreatedBy("admin user from token");
        orderEntity.setUpdatedAt(now);
        orderEntity.setUpdatedBy("admin user from token");
        orderEntity.setPaymentStatus(StockReplenishmentPaymentStatus.PENDING);
        return orderEntity;
    }

    private void validateStockReplenishmentOrderRequest(StockReplenishmentOrderRequest request) {
//        if (request == null) {
//            throw new StockReplenishmentException();
//        }
//        if (!isWarehouseExist(request.getWarehouseId())) {
//            throw new StockReplenishmentException();
//        }
//        if (!isSupplierExist(request.getSupplierId())) {
//            throw new StockReplenishmentException();
//        }
    }

    private boolean isWarehouseExist(long warehouseId) {
        // call the facility api and check for existing warehouse by this id
        return true;
    }

    private boolean isSupplierExist(long supplierId) {
        // call the supplier api and check for existing supplier by this id
        return true;
    }

    private String createOrderNumber() {
        return "1234ABC";
    }
}
