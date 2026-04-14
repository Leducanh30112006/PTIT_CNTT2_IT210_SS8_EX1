package com.ra.ptit_cntt2_it210_ss8_btvn_ex1;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {
    @NotBlank(message = "Tên người nhận không được để trống hoặc chỉ chứa khoảng trắng")
    private String receiverName;

    @NotBlank(message = "Địa chỉ chi tiết không được để trống hoặc chỉ chứa khoảng trắng")
    private String detailedAddress;

    // Getters and Setters...
}
