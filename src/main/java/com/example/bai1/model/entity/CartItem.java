package com.example.bai1.model.entity;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CartItem {
    @NotNull
    private Long id;
    @NotBlank
    private String userId;
    @NotBlank
    private String productId;
    @Min(value = 1)
    private Integer quantity;
}
