package com.ra.ptit_cntt2_it210_ss8_btvn_ex1;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {


        // Logic lưu database ở đây...
        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}