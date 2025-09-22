package in.bushansirgur.foodiesapi.entity;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id; // Primary key for MySQL

    private String foodId;
    private int quantity;
    private String name;
    private String description;
    private double price;
    private String category;
    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private OrderEntity order; // Link back to the OrderEntity
}
