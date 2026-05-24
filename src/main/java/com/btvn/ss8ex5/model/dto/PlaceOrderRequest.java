package com.btvn.ss8ex5.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PlaceOrderRequest {
    @NotBlank(message = "Mã không được để trống")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Mã không hợp lệ!(Ví dụ: VNM, SSI).")
    private String stockCode;

    @NotNull(message = "Số lượng đặt lệnh không được để trống")
    @Min(value = 100, message = "Số lượng đặt lệnh tối thiểu là 100 cổ phiếu.")
    private Integer quantity;

    @NotNull(message = "Giá đặt lệnh không được để trống")
    @Positive(message = "Giá đặt lệnh phải lớn hơn 0")
    private Double price;

    @NotBlank(message = "Loại lệnh không được để trống")
    @Pattern(regexp = "^(BUY|SELL)$", message = "Loại lệnh chỉ có thể là BUY hoặc SELL.")
    private String orderType;

    public boolean isValidLotSize() {
        return this.quantity != null && this.quantity % 100 == 0;
    }
}