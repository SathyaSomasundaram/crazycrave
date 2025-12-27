package in.sss.crazycrave.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import in.sss.crazycrave.io.FoodRequest;
import in.sss.crazycrave.io.FoodResponse;

public interface FoodService {
    

    String uploadFileS3(MultipartFile file);

    FoodResponse addFood(FoodRequest request, MultipartFile file) throws IOException;

    FoodResponse getFood(String id);
    List<FoodResponse> getFoods();
    void deleteFood(String id);
    void deleteFoodS3(String id);
}
