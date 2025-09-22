package in.bushansirgur.foodiesapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import in.bushansirgur.foodiesapi.io.CartRequest;
import in.bushansirgur.foodiesapi.io.CartResponse;
import in.bushansirgur.foodiesapi.service.CartService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
  private final CartService cartService;

  @PostMapping
  public CartResponse addToCart(@RequestBody CartRequest request) {
    String foodId = request.getFoodId();

    if (foodId == null || foodId.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Food Id");
    }
    return cartService.addToCart(request);
  }

  @GetMapping
  public CartResponse getCart() {
    return cartService.getCart();
  }

  @DeleteMapping
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void clearCart() {
    cartService.clearCart();
  }
  @DeleteMapping("/delete")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteFromCart(@RequestBody CartRequest request) {
    cartService.deleteFromCart(request);
  }

  @PostMapping("/remove")
  public CartResponse removeFromCart(@RequestBody CartRequest request) {
    String foodId = request.getFoodId();
    if (request.getFoodId() == null || foodId.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Food Id");
    }
    return cartService.removeFromCart(request);
  }
}
