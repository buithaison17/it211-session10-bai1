package com.example.bai1.controller;

import com.example.bai1.model.dto.response.ApiDataResponse;
import com.example.bai1.model.entity.CartItem;
import com.example.bai1.service.CartItemService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@AllArgsConstructor
@Slf4j
public class CartItemController {
    private CartItemService cartItemService;

    @PostMapping("/add")
    public ResponseEntity<ApiDataResponse<CartItem>> createCartItem(@Valid @RequestBody CartItem cartItem) {
        log.info("Thêm thành công sản phẩm {}", cartItemService.createCartItem(cartItem));
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Create cart item successfully",
                cartItemService.createCartItem(cartItem),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiDataResponse<List<CartItem>>> getCartItems(@PathVariable String userId) {
        log.info("Lấy thành công danh sách cart items");
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get cart items successfully",
                cartItemService.getCartItemByUserId(userId),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
