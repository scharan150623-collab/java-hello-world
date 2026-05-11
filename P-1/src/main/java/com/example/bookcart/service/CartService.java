package com.example.bookcart.service;

import com.example.bookcart.dto.AddCartItemRequest;
import com.example.bookcart.dto.CartItemResponse;
import com.example.bookcart.entity.CartItem;
import com.example.bookcart.exception.CartItemNotFoundException;
import com.example.bookcart.exception.InvalidQuantityException;
import com.example.bookcart.repository.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;

    public CartService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    @Transactional
    public CartItemResponse addBookToCart(AddCartItemRequest request) {
        validateQuantity(request.getQuantity());

        CartItem cartItem = cartItemRepository.findByUserIdAndBookId(request.getUserId(), request.getBookId())
                .map(existingItem -> {
                    existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
                    existingItem.setBookTitle(request.getBookTitle());
                    existingItem.setPrice(request.getPrice());
                    return existingItem;
                })
                .orElseGet(() -> new CartItem(
                        request.getUserId(),
                        request.getBookId(),
                        request.getBookTitle(),
                        request.getPrice(),
                        request.getQuantity()
                ));

        return CartItemResponse.from(cartItemRepository.save(cartItem));
    }

    @Transactional(readOnly = true)
    public List<CartItemResponse> getCartItemsByUserId(Long userId) {
        return cartItemRepository.findByUserId(userId)
                .stream()
                .map(CartItemResponse::from)
                .toList();
    }

    @Transactional
    public CartItemResponse updateQuantity(Long cartItemId, Integer quantity) {
        validateQuantity(quantity);

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new CartItemNotFoundException(cartItemId));

        cartItem.setQuantity(quantity);
        return CartItemResponse.from(cartItemRepository.save(cartItem));
    }

    @Transactional
    public void removeCartItem(Long cartItemId) {
        if (!cartItemRepository.existsById(cartItemId)) {
            throw new CartItemNotFoundException(cartItemId);
        }

        cartItemRepository.deleteById(cartItemId);
    }

    private void validateQuantity(Integer quantity) {
        if (quantity == null || quantity < 1) {
            throw new InvalidQuantityException(quantity);
        }
    }
}
