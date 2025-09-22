package in.bushansirgur.foodiesapi.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashMap;
import java.util.Map;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "carts")
public class CartEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(length = 36)  // UUID string length
    private String id;

    private String userId;

    // Map of food items (food_id -> quantity)
    @ElementCollection
    @CollectionTable(
        name = "cart_items",
        joinColumns = @JoinColumn(name = "cart_id", referencedColumnName = "id")
    )
    @MapKeyColumn(name = "food_id")
    @Column(name = "quantity")
    private Map<String, Integer> items = new HashMap<>();

    // Convenience constructor
    public CartEntity(String userId, Map<String, Integer> items) {
        this.userId = userId;
        this.items = items;
    }
}
