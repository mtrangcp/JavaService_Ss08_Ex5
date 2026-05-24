package com.btvn.ss8ex5.controller;

import com.stock.engine.dto.PlaceOrderRequest;
import com.stock.engine.entity.StockOrder;
import com.stock.engine.service.PlaceOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class PlaceOrderController {

    private final PlaceOrderService placeOrderService;

    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(
            @RequestHeader(value = "X-User", defaultValue = "GUEST") String username,
            @Valid @RequestBody PlaceOrderRequest request) {

        // Kiểm tra bổ sung cho bẫy Lot Size chia hết cho 100
        if (!request.isValidLotSize()) {
            return ResponseEntity.badRequest().body(java.util.Map.of(
                    "error", "Bad Request",
                    "message", "Số lượng đặt lệnh không hợp lệ! Khối lượng đặt phải là bội số của 100 (Ví dụ: 100, 200, 1500)."
            ));
        }

        StockOrder savedOrder = placeOrderService.placeOrder(request, username);
        return ResponseEntity.ok(savedOrder);
    }
}