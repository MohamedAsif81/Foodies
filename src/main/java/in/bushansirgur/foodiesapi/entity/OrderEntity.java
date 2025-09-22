package in.bushansirgur.foodiesapi.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String userId;
    private String userName;
    private String userAddress;
    private String phoneNumber;
    private String email;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    private List<OrderItem> orderedItems = new ArrayList<>();

    private double amount;

    private String currency = "INR";
    // From Cashfree webhook (optional)

    private String orderStatus; // PENDING, CONFIRMED, SHIPPED, etc.
    private String paymentStatus; // INITIATED, SUCCESS, FAILED, REFUNDED

    private LocalDateTime createdAt;

    private boolean verified; // webhook verification flag

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

}
