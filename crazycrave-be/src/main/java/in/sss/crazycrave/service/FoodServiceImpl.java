package in.sss.crazycrave.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import in.sss.crazycrave.entity.FoodEntity;
import in.sss.crazycrave.io.FoodRequest;
import in.sss.crazycrave.io.FoodResponse;
import in.sss.crazycrave.repository.FoodRepository;
import lombok.AllArgsConstructor;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest.Builder;
@Service
public class FoodServiceImpl implements FoodService{
    
    @Autowired
    private S3Client s3Client;
    @Autowired
    private FoodRepository foodRepository;
    @Value("${aws.s3.bucketname}")
    private String bucketName;
    @Value("${file.upload-dir}")
    private String uploadDir;
    
    @Override
    public String uploadFileS3(MultipartFile file) {
        String filenameExtension = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")+1);
        String key = UUID.randomUUID().toString()+"."+filenameExtension;
        try{
            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .acl("public-read")
                .contentType(file.getContentType())
                .build();
            PutObjectResponse response = s3Client.putObject(putObjectRequest, RequestBody.fromBytes(file.getBytes()));
            if(response.sdkHttpResponse().isSuccessful()){
                return "https://"+bucketName+".s3.amazonaws.com/"+key;
            }
            else{
               throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, " file upload failed"); 
            }
        }catch(IOException ex){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "An error occured on file upload");

        }
    }
    public boolean deleteFile(String filename){
        DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
            .bucket(bucketName)
            .key(filename)
            .build();
        s3Client.deleteObject(deleteObjectRequest);
        return true;
    }
    public String uploadFileLocal(MultipartFile file) {
        try {
            File directory = new File(uploadDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String extension = file.getOriginalFilename()
                    .substring(file.getOriginalFilename().lastIndexOf("."));

            String filename = UUID.randomUUID() + extension;
            Path filePath = Paths.get(uploadDir, filename);

            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return  filename;

        } catch (IOException e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "File upload failed"
            );
        }
    }
    @Override
    public FoodResponse addFood(FoodRequest request, MultipartFile file) throws IOException {
        FoodEntity newFoodEntity = convertToEntity(request);
        String imageUrl = uploadFileLocal(file);
        newFoodEntity.setImageUrl(imageUrl);
        newFoodEntity.setImage(file.getBytes());
        newFoodEntity.setImageType(file.getContentType());
        newFoodEntity = foodRepository.save(newFoodEntity);
        return convertToResponse(newFoodEntity);

    }
    
    private FoodEntity convertToEntity(FoodRequest request) {
        return FoodEntity.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(request.getCategory())
                // .imageUrl(request.getImageUrl())
                .build();
    }
    private FoodResponse convertToResponse(FoodEntity entity) {
        String base64Image = "";
        if (entity.getImage() != null) {
            base64Image = "data:" + entity.getImageType() + ";base64," + 
                        Base64.getEncoder().encodeToString(entity.getImage());
        }
        return FoodResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .category(entity.getCategory())
                .price(entity.getPrice())
                // .imageUrl(entity.getImageUrl())
                .imageUrl(base64Image)
                .build();
    }
    @Override
    public FoodResponse getFood(String id) {
        FoodEntity foodItem = foodRepository.findById(id).orElse(new FoodEntity());
        return convertToResponse(foodItem);
    }
    @Override
    public List<FoodResponse> getFoods() {
        List<FoodEntity> foodEntries = foodRepository.findAll();
        
        return  foodEntries.stream().map(item -> convertToResponse(item)).collect(Collectors.toList());
    }
    @Override
    public void deleteFood(String id) {
        foodRepository.deleteById(id);
        
    }
    @Override
    public void deleteFoodS3(String id) {
        FoodResponse response = getFood(id);
        String imageUrl = response.getImageUrl();
        String filename = imageUrl.substring(imageUrl.lastIndexOf("/")+1);
        boolean isFileDelete = deleteFile(filename);
        if (isFileDelete)
            foodRepository.deleteById(response.getId());
    }


}
