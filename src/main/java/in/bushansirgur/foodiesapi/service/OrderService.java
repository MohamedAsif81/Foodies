package in.bushansirgur.foodiesapi.service;

import java.util.List;

import in.bushansirgur.foodiesapi.entity.OrderEntity;
import in.bushansirgur.foodiesapi.io.OrderRequest;
import in.bushansirgur.foodiesapi.io.OrderResponse;

public interface OrderService {
    OrderResponse createOrder(OrderRequest request);

    List<OrderResponse> getUserOrders();

    List<OrderResponse> getOrderOfAllUsers();

    void updateOrderStatus(String orderId, String status);

    void removeOrder(String orderId);

    OrderEntity getOrderById(String orderId);

    void updatePaymentStatus(String orderId, String status);
}
