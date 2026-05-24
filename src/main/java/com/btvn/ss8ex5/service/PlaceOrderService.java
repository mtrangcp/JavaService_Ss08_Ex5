package com.btvn.ss8ex5.service;

import com.btvn.ss8ex5.exception.MarginViolationException;
import com.btvn.ss8ex5.model.dto.PlaceOrderRequest;
import com.btvn.ss8ex5.model.entity.StockOrder;
import com.btvn.ss8ex5.repository.StockOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlaceOrderService {

    private final StockOrderRepository orderRepository;
    private static final double REFERENCE_PRICE = 100.0;

    @Transactional
    public StockOrder placeOrder(PlaceOrderRequest request, String username) {
        log.info("[CORE-ENGINE] Vượt qua 3 lớp phòng thủ bảo mật. Đang tính toán khớp lệnh lõi...");

        double maxPrice = REFERENCE_PRICE * 1.07;
        double minPrice = REFERENCE_PRICE * 0.93;

        if (request.getPrice() < minPrice || request.getPrice() > maxPrice) {
            throw new MarginViolationException(String.format(
                    "Lệnh bị từ chối! Giá đặt lệnh (%.1f) vượt quá biên độ 7%% của sàn. Giá cho phép từ %.1f đến %.1f",
                    request.getPrice(), minPrice, maxPrice));
        }

        StockOrder order = StockOrder.builder()
                .stockCode(request.getStockCode())
                .quantity(request.getQuantity())
                .price(request.getPrice())
                .orderType(request.getOrderType())
                .username(username)
                .build();

        return orderRepository.save(order);
    }
}