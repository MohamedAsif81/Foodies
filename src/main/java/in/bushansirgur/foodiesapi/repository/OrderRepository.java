package in.bushansirgur.foodiesapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.bushansirgur.foodiesapi.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity,String> {
  List<OrderEntity> findByUserId(String userId);

  
}
