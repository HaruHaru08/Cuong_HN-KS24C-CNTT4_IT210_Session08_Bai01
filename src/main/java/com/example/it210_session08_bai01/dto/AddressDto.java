package com.example.it210_session08_bai01.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {

    // @NotBlank thay thế cho @NotNull để chặn cả chuỗi rỗng và khoảng trắng
    @NotBlank(message = "Tên người nhận không được để trống")
    private String receiverName;

    @NotBlank(message = "Địa chỉ chi tiết tuyệt đối không được để trống")
    private String detailedAddress;

    // Getters and Setters...
    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }

    public String getDetailedAddress() { return detailedAddress; }
    public void setDetailedAddress(String detailedAddress) { this.detailedAddress = detailedAddress; }
}
