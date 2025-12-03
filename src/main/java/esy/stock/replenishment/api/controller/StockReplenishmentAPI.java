package esy.stock.replenishment.api.controller;

import esy.stock.replenishment.api.model.request.StockReplenishmentOrderRequest;
import esy.stock.replenishment.api.model.response.StockReplenishmentOrderResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface StockReplenishmentAPI {

    ResponseEntity<StockReplenishmentOrderResponse> createDraftStockReplenishmentOrder(@RequestBody @Valid StockReplenishmentOrderRequest request);

    ResponseEntity<Void> createStockReplenishmentOrder(@RequestBody @Valid StockReplenishmentOrderRequest request);
    ResponseEntity<Void> addStockReplenishmentOrderItem(@RequestBody @Valid Object request);
//    ResponseEntity<Void> makeStockReplenishmentOrderPayment(@RequestBody @Valid Object request);
//    ResponseEntity<Void> completeStockReplenishmentOrder(@RequestBody @Valid Object request);
//    ResponseEntity<Void> partiallyCompleteStockReplenishmentOrder(@RequestBody @Valid Object request);
//    ResponseEntity<Void> createStockReplenishmentOrderInvoice(@RequestBody @Valid Object request);
//    ResponseEntity<Object> getAllStockReplenishmentOrders();
//    ResponseEntity<Object> getStockReplenishmentOrder(@RequestBody @Valid Object request);
//    ResponseEntity<Void> cancelStockReplenishmentOrder(@RequestBody @Valid Object request);


}
