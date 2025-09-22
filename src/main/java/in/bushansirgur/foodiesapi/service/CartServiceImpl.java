package in.bushansirgur.foodiesapi.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import in.bushansirgur.foodiesapi.entity.CartEntity;
import in.bushansirgur.foodiesapi.io.CartRequest;
import in.bushansirgur.foodiesapi.io.CartResponse;
import in.bushansirgur.foodiesapi.repository.CartRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
  private final CartRepository cartRepository;
  private final UserService userService;

  @Override
  public CartResponse addToCart(CartRequest request) {
    String logginUserId = userService.findByUserId();

    Optional<CartEntity> cartOptional = cartRepository.findByUserId(logginUserId);

    CartEntity cart = cartOptional.orElseGet(() -> new CartEntity(logginUserId, new HashMap<>()));

    Map<String, Integer> cartItems = cart.getItems();

    cartItems.put(request.getFoodId(), cartItems.getOrDefault(request.getFoodId(), 0) + 1);

    cart.setItems(cartItems);

    cart = cartRepository.save(cart);
    return convertToResponse(cart);
  }

  private CartResponse convertToResponse(CartEntity entity) {
    return CartResponse.builder()
        .id(entity.getId())
        .userId(entity.getUserId())
        .items(entity.getItems()).build();
  }

  @Override
  public CartResponse getCart() {
    String logginUserId = userService.findByUserId();
    CartEntity entity = cartRepository.findByUserId(logginUserId)
        .orElse(new CartEntity(null, logginUserId, new HashMap<>()));
    return convertToResponse(entity);
  }

  @Override
  @Transactional
  public void clearCart() {
    String logginUserId = userService.findByUserId();
    cartRepository.deleteByUserId(logginUserId);
  }
@Override
public CartResponse removeFromCart(CartRequest request) {
    String logginUserId = userService.findByUserId();
    CartEntity cart = cartRepository.findByUserId(logginUserId)
        .orElseThrow(() -> new RuntimeException("Cart Not Found"));

    Map<String, Integer> cartItems = cart.getItems();

    if (cartItems.containsKey(request.getFoodId())) {
        int qty = cartItems.get(request.getFoodId());
        if (qty > 1) {
            cartItems.put(request.getFoodId(), qty - 1);
        } else {
            // if qty == 1, remove completely
            cartItems.remove(request.getFoodId());
        }
        cart = cartRepository.save(cart);
    }

    return convertToResponse(cart);
}
@Override
public CartResponse deleteFromCart(CartRequest request) {
    String logginUserId = userService.findByUserId();
    CartEntity cart = cartRepository.findByUserId(logginUserId)
        .orElseThrow(() -> new RuntimeException("Cart Not Found"));

    Map<String, Integer> cartItems = cart.getItems();

    if (cartItems.containsKey(request.getFoodId())) {
            cartItems.remove(request.getFoodId());
        cart = cartRepository.save(cart);
    }

    return convertToResponse(cart);
}

@Override
public void deleteFromCart(String cartId) {
  cartRepository.deleteById(cartId);
  System.out.println("called");
}

}
