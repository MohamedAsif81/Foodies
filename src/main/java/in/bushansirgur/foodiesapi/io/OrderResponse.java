package in.bushansirgur.foodiesapi.io;

import java.time.LocalDateTime;
import java.util.List;

import in.bushansirgur.foodiesapi.entity.OrderItem;
import lombok.Builder;
import lombok.Data;
@Data
@Builder
public class OrderResponse {
    private String id;
    private String userId;
    private String userName;
    private String userAddress;
    private String phoneNumber;
    private String email;
    private double amount;
    private String currency;
    private String paymentStatus;
    private String orderStatus;
    private List<OrderItem> orderedItems;
    private LocalDateTime createdAt;
}
