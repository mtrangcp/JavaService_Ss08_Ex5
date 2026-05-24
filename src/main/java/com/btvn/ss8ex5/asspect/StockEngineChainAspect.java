package com.btvn.ss8ex5.asspect;

import com.btvn.ss8ex5.exception.InsufficientFundsException;
import com.btvn.ss8ex5.exception.MarketClosedException;
import com.btvn.ss8ex5.model.dto.PlaceOrderRequest;
import com.btvn.ss8ex5.model.entity.AccountBalance;
import com.btvn.ss8ex5.repository.AccountBalanceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.time.LocalTime;

@Aspect
@Component
@Slf4j
public class StockEngineChainAspect {

    @Aspect
    @Component
    @Order(1)
    public static class LoggingOrderAspect {
        @Before("execution(* com.btvn.ss8ex5.service.PlaceOrderService.placeOrder(..)) && args(request, username)")
        public void logRawRequest(PlaceOrderRequest request, String username) {
            log.info("[CHAIN-STAGE-1] [LOGGING] Nhận yêu cầu đặt lệnh thô: User '{}' muốn {} mã {} - Số lượng: {}, Giá: {}",
                    username, request.getOrderType(), request.getStockCode(), request.getQuantity(), request.getPrice());
        }
    }

    @Aspect
    @Component
    @Order(2)
    public static class TradingTimeAspect {
        @Before("execution(* com.btvn.ss8ex5.service.PlaceOrderService.placeOrder(..))")
        public void checkTradingTime() {
            log.info("[CHAIN-STAGE-2] [TIME-CHECK] Kiểm tra khung giờ giao dịch...");
            LocalTime now = LocalTime.now();
            LocalTime marketOpen = LocalTime.of(9, 0);
            LocalTime marketClose = LocalTime.of(15, 0);

            if (now.isBefore(marketOpen) || now.isAfter(marketClose)) {
                throw new MarketClosedException("Đặt lệnh thất bại! Sàn đang đóng cửa. Khung giờ giao dịch từ 09:00 đến 15:00.");
            }
        }
    }


    @Aspect
    @Component
    @Order(3)
    @RequiredArgsConstructor
    public static class BalanceValidationAspect {
        private final AccountBalanceRepository balanceRepository;

        @Before("execution(* com.btvn.ss8ex5.service.PlaceOrderService.placeOrder(..)) && args(request, username)")
        public void validateFunds(PlaceOrderRequest request, String username) {
            log.info("[CHAIN-STAGE-3] [BALANCE-CHECK] Đang truy vấn db kiểm tra số dư của tài khoản: {}", username);

            if ("BUY".equalsIgnoreCase(request.getOrderType())) {
                AccountBalance balance = balanceRepository.findById(username)
                        .orElseThrow(() -> new InsufficientFundsException("Tài khoản người dùng không tồn tại!"));

                double totalCost = request.getQuantity() * request.getPrice();
                if (balance.getCashAvailable() < totalCost) {
                    throw new InsufficientFundsException(String.format(
                            "Đặt lệnh thất bại! Số dư không đủ. Chi phí lệnh: %,.2f VND, Số dư hiện tại: %,.2f VND",
                            totalCost, balance.getCashAvailable()));
                }
            }
        }
    }
}