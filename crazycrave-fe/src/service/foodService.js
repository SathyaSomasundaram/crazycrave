import axios from "axios";


const API_URL = "http://localhost:8080/api/foods";

export const addFood = async (foodData , image )=>{
    const formData = new FormData();
        formData.append("food", JSON.stringify(foodData));
        formData.append("file", image);
        try{
                    await axios.post(API_URL, formData, 
                        {headers: {"Content-Type":"multipart/form-Data"}}
                    );
                    
                } catch (error){
                    
                    console.log(error);
                    throw error;
        
                }
}
export const getFood = async () => {
    try{
        const response =  await axios.get(API_URL);
        console.log("response ...",response);
        return response
    }catch(error){
        console.log("Error fetching foof list", error);
        throw error;
    }
}
export const deleteFood = async (id)=>{
    try{
        const response = await axios.delete(API_URL+"/"+id);
        return response.status ===204;
    }catch(error){
        console.log("Error deleting the food item",error);
        throw error;

    }
}