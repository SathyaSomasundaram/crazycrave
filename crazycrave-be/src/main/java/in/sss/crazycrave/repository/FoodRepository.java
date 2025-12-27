package in.sss.crazycrave.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import in.sss.crazycrave.entity.FoodEntity;

@Repository
public interface FoodRepository extends MongoRepository<FoodEntity,String> {

    
}
