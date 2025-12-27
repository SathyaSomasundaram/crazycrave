package in.sss.crazycrave.controller;

import java.io.IOException;
import java.net.http.HttpClient;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import in.sss.crazycrave.io.FoodRequest;
import in.sss.crazycrave.io.FoodResponse;
import in.sss.crazycrave.service.FoodService;
import tools.jackson.databind.ObjectMapper;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/foods")
@CrossOrigin("*")
public class FoodController {
    
	@Autowired
    private FoodService foodService;
    @PostMapping
    public ResponseEntity<FoodResponse> addFood(@RequestPart("food") String foodString, @RequestPart("file") MultipartFile file){
        ObjectMapper objectMapper = new ObjectMapper();
        FoodRequest request = null;
        request = objectMapper.readValue(foodString, FoodRequest.class);
        try {
            FoodResponse response = foodService.addFood(request, file);
            return new ResponseEntity<>(response,HttpStatus.CREATED);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error processing",e);
        }
    
    }

    @DeleteMapping("/{param}")
    public void deleteFood(@PathVariable String param){

        foodService.deleteFood(param);

    }
    @GetMapping("/{param}")
    public FoodResponse getFood(@PathVariable String param) {
        FoodResponse response = foodService.getFood(param);
        return response;
    }
    @GetMapping
    public List<FoodResponse> getFood() {
        return foodService.getFoods() ;
    }
    
}
