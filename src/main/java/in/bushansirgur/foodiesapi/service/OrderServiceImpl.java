package in.bushansirgur.foodiesapi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import in.bushansirgur.foodiesapi.entity.OrderEntity;
import in.bushansirgur.foodiesapi.entity.OrderItem;
import in.bushansirgur.foodiesapi.io.OrderRequest;
import in.bushansirgur.foodiesapi.io.OrderResponse;
import in.bushansirgur.foodiesapi.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import jakarta.transaction.Transactional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserService userService;
    private final CartService cartService;

    @Override
    public OrderResponse createOrder(OrderRequest request) {
        String userId = userService.findByUserId();

        OrderEntity order = OrderEntity.builder()
                .userId(userId)
                .userName(request.getUserName())
                .email(request.getEmail())
                .userAddress(request.getUserAddress())
                .phoneNumber(request.getPhoneNumber())
                .amount(request.getAmount())
                .currency("INR")
                .orderStatus("Food Preparing") // default for new order
                .paymentStatus("INITIATED") // optional
                .build();
        List<OrderItem> items = request.getOrderedItems() != null ? request.getOrderedItems() : new ArrayList<>();
        for (OrderItem item : items) {
            item.setOrder(order); // no final needed
        }
        order.setOrderedItems(items);
        order = orderRepository.save(order);

        order = orderRepository.save(order);
        cartService.clearCart();
        return convertToResponse(order);
    }

    @Override
    public List<OrderResponse> getUserOrders() {
        String userId = userService.findByUserId();
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderResponse> getOrderOfAllUsers() {
        return orderRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void updateOrderStatus(String orderId, String status) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setOrderStatus(status);
        orderRepository.save(order);
    }

    @Override
    public void removeOrder(String orderId) {
        orderRepository.deleteById(orderId);
    }

    @Override
    public OrderEntity getOrderById(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new UsernameNotFoundException("Order not found"));
    }

    private OrderResponse convertToResponse(OrderEntity order) {
    // Convert List<OrderItem> -> List<OrderItemResponse>
    List<OrderItem> itemsResponse = order.getOrderedItems().stream()
            .map(item -> OrderItem.builder()
                    .id(item.getId())
                    .foodId(item.getFoodId())
                    .name(item.getName())
                    .description(item.getDescription())
                    .category(item.getCategory())
                    .price(item.getPrice())
                    .quantity(item.getQuantity())
                    .imageUrl(item.getImageUrl())
                    .build())
            .toList();

    return OrderResponse.builder()
            .id(order.getId())
            .userId(order.getUserId())
            .userName(order.getUserName())
            .userAddress(order.getUserAddress())
            .phoneNumber(order.getPhoneNumber())
            .email(order.getEmail())
            .amount(order.getAmount())
            .currency(order.getCurrency())
            .orderStatus(order.getOrderStatus())
            .paymentStatus(order.getPaymentStatus())
            .orderedItems(itemsResponse) // now it's List<OrderItemResponse>
            .createdAt(order.getCreatedAt())
            .build();
}


    @Override
    public void updatePaymentStatus(String orderId, String status) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setPaymentStatus(status);
        orderRepository.save(order);
    }
}
