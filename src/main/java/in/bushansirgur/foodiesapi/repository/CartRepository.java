package in.bushansirgur.foodiesapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.bushansirgur.foodiesapi.entity.CartEntity;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartEntity,String>{
  Optional<CartEntity> findByUserId(String userId);
  void deleteByUserId(String id);
}
