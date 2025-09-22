package in.bushansirgur.foodiesapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.bushansirgur.foodiesapi.entity.FoodEntity;
@Repository
public interface FoodRepository extends JpaRepository<FoodEntity,String>{
  
}
