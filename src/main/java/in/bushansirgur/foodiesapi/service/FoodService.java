package in.bushansirgur.foodiesapi.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import in.bushansirgur.foodiesapi.io.FoodRequest;
import in.bushansirgur.foodiesapi.io.FoodResponse;

public interface FoodService {
  // String uploadFile(MultipartFile file);

  FoodResponse addFood(FoodRequest request,MultipartFile file);
  
  List<FoodResponse> readFoods();

  FoodResponse getFoodById(String id);

  boolean deleteFile(String fileName);

  void deleteFoodById(String id);

  
}
