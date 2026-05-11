package com.example.bookcart.dto;

import com.example.bookcart.entity.CartItem;

import java.math.BigDecimal;

public class CartItemResponse {

    private Long id;
    private Long userId;
    private Long bookId;
    private String bookTitle;
    private BigDecimal price;
    private Integer quantity;
    private BigDecimal totalPrice;

    public CartItemResponse(Long id, Long userId, Long bookId, String bookTitle, BigDecimal price,
                            Integer quantity, BigDecimal totalPrice) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.price = price;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public static CartItemResponse from(CartItem cartItem) {
        return new CartItemResponse(
                cartItem.getId(),
                cartItem.getUserId(),
                cartItem.getBookId(),
                cartItem.getBookTitle(),
                cartItem.getPrice(),
                cartItem.getQuantity(),
                cartItem.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity()))
        );
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getBookId() {
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }
}
