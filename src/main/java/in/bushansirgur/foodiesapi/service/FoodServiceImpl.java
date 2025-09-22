package in.bushansirgur.foodiesapi.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import in.bushansirgur.foodiesapi.entity.FoodEntity;
import in.bushansirgur.foodiesapi.io.FoodRequest;
import in.bushansirgur.foodiesapi.io.FoodResponse;
import in.bushansirgur.foodiesapi.repository.FoodRepository;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FoodServiceImpl implements FoodService {
    private final FoodRepository foodRepository;
    private final ImageUploadService imageUploadService;
    private final Cloudinary cloudinary;
    
    // Folder where files will be saved
    // private final String uploadDir = "uploads"; // relative path OR absolute path

    // public String uploadFile(MultipartFile file) {
    // File directory = new File(uploadDir);
    // if (!directory.exists()) {
    // directory.mkdirs();
    // }

    // String originalFilename = file.getOriginalFilename();
    // String fileExtension = "";
    // if (originalFilename != null && originalFilename.contains(".")) {
    // fileExtension =
    // originalFilename.substring(originalFilename.lastIndexOf("."));
    // }

    // String uniqueFileName = UUID.randomUUID().toString() + fileExtension;
    // Path filePath = Paths.get(uploadDir, uniqueFileName);

    // try {
    // Files.write(filePath, file.getBytes());

    // // Public URL instead of local path
    // return "/" + uploadDir + "/" + uniqueFileName;

    // } catch (IOException e) {
    // throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "File
    // upload failed", e);
    // }
    // }

    public FoodResponse addFood(FoodRequest request, MultipartFile file) {

        FoodEntity newFoodEntity = convertToFoodEntity(request);
        String imageUrl = "";
        try {
            imageUrl = imageUploadService.uploadFile(file);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Image upload Failed...");
        }
        newFoodEntity.setImageUrl(imageUrl);
        newFoodEntity = foodRepository.save(newFoodEntity);

        return convertToResponse(newFoodEntity);
    }

    private FoodEntity convertToFoodEntity(FoodRequest request) {
        return FoodEntity.builder()
                .name(request.getName())
                .description(request.getDescription())
                .category(request.getCategory())
                .price(request.getPrice())
                .build();
    }

    private FoodResponse convertToResponse(FoodEntity entity) {
        return FoodResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .category(entity.getCategory())
                .price(entity.getPrice())
                .imageUrl(entity.getImageUrl())
                .build();
    }

    @Override
    public List<FoodResponse> readFoods() {
        List<FoodEntity> lists = foodRepository.findAll();
        return lists.stream().map(list -> convertToResponse(list)).collect(Collectors.toList());
    }

    @Override
    public FoodResponse getFoodById(String id) {
        FoodEntity exsistingFood = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found for the id :" + id));
        return convertToResponse(exsistingFood);
    }

    @Override
    public void deleteFoodById(String id) {
        FoodEntity entity = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found by id:" + id));
        if (deleteFile(entity.getImageUrl()))
            foodRepository.delete(entity);
    }

    @Override
public boolean deleteFile(String fileUrl) {
    try {
        // Extract public ID from URL
        // Remove https://res.cloudinary.com/.../upload/ part
        int uploadIndex = fileUrl.indexOf("/upload/");
        if (uploadIndex == -1) {
            throw new RuntimeException("Invalid Cloudinary URL");
        }

        String publicId = fileUrl.substring(uploadIndex + 8); // skip "/upload/"
        // Remove version part (e.g., v1758339665)
        if (publicId.startsWith("v")) {
            int slashIndex = publicId.indexOf("/");
            if (slashIndex != -1) {
                publicId = publicId.substring(slashIndex + 1);
            }
        }

        // Now publicId is something like "products/heln6xelubyc8dbtvpqw"

        Map result = cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
        System.out.println("Deleted result: " + result);
        return true;
    } catch (Exception e) {
        throw new RuntimeException("Failed to delete image from Cloudinary", e);
    }
}


}
