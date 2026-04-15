package com.example.it210_session08_bai01.controller;

import com.example.it210_session08_bai01.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    // Bắt buộc phải có @Valid để kích hoạt kiểm tra AddressDto
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {

        // Nếu code chạy vào đến đây, nghĩa là dữ liệu đã hợp lệ (không null, không trắng)
        // Logic lưu database ở đây...

        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}
