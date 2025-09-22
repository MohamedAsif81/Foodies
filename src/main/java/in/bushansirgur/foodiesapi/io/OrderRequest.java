package in.bushansirgur.foodiesapi.io;

import java.util.List;

import in.bushansirgur.foodiesapi.entity.OrderItem;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderRequest {
  private String userName;
  private String email;
  private String userAddress;
  private String phoneNumber;
  private List<OrderItem> orderedItems;
  private String orderStatus = "PENDING"; // usually default = "PENDING"
  private double amount;
}
