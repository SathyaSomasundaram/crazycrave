import axios from "axios";
import React, {  useEffect, useState } from "react";
import { toast } from "react-toastify";
import { getFood , deleteFood} from "../../service/foodService";


const ListFood = () => {

  const [listFood , setListFood] = useState([]);

  const fetchList = async () =>{
    try{
    const response = await getFood();
    console.log(response.data);
    if(response){ 
        setListFood(response.data);
    }
    }catch(error){
        toast.error("Error while fetching records");
    }
    
  }

  const deleteFoodItem = async (id) =>{
    try{
    const response = await deleteFood(id);
    if(response){
    toast.success("Removed successfully");
    fetchList();
    }
    }
    catch(error){
        toast.error("Unable to remove the item");
    }
     fetchList();
  }
   useEffect(() => {
    fetchList();
  }, []);
 
  return(
    <div className="py-5 row justify-content-center">
        <div className = "col-11 card">
            <table className="table">
                <thead>
                    <tr>
                        <th>Tmage</th>
                        <th>Name</th>
                        <th>Category</th>
                        <th>Price</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    {
                        listFood.map((item, index)=>{
                                return(
                                    <tr key = {index}>
                                        <td>
                                            <img src = {item.imageUrl} alt="" height={48} width={48} />
                                        </td>
                                        <td>{item.name}</td>
                                        <td>{item.category}</td>
                                        <td>&#8377;{item.price}</td>
                                        <td className="text-danger" onClick={()=> deleteFoodItem(item.id)}>
                                            <i className="bi bi-x-circle-fill"></i>
                                        </td>
                                    </tr>
                                )
                        })
                    }
                </tbody>
            </table>
        </div>
    </div>
  )
}

export default ListFood;