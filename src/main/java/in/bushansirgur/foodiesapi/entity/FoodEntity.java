package in.bushansirgur.foodiesapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Entity
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "foods")
public class FoodEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID) // or AUTO if you use numeric
  private String id;

  private String name;
  private String description;
  private double price;
  private String category;
  private String imageUrl;
}
