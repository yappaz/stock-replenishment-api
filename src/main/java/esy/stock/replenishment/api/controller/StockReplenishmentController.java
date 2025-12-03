package esy.stock.replenishment.api.controller;

import esy.stock.replenishment.api.model.request.StockReplenishmentOrderRequest;
import esy.stock.replenishment.api.model.response.StockReplenishmentOrderResponse;
import esy.stock.replenishment.api.service.StockReplenishmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/stock-replenishment")
public class StockReplenishmentController implements StockReplenishmentAPI {

    private final StockReplenishmentService stockReplenishmentService;

    @Override
    public ResponseEntity<StockReplenishmentOrderResponse> createDraftStockReplenishmentOrder(StockReplenishmentOrderRequest request) {
        StockReplenishmentOrderResponse response = stockReplenishmentService.createStockReplenishmentOrder(request);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Void> createStockReplenishmentOrder(StockReplenishmentOrderRequest request) {
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<Void> addStockReplenishmentOrderItem(Object request) {
        return null;
    }
}
