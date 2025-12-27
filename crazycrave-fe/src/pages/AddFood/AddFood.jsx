import React, { useState , useEffect} from "react";
import { assests } from "../../assets/assests";
import { addFood } from "../../service/foodService";
import { toast } from "react-toastify";

const AddFood = () => {
  const [image, setImage] = useState(false);
  const [preview, setPreview] = useState(null);
  const [data, setData] = useState({
    name: "",
    description: "",
    price: "",
    category: "",
  });
  useEffect(() => {
    if (!image) {
      setPreview(null);
      return;
    }

    const objectUrl = URL.createObjectURL(image);
    setPreview(objectUrl);

    return () => {
      URL.revokeObjectURL(objectUrl);
    };
  }, [image]);

  const onChangeHandler = (event) => {
    const name = event.target.name;
    const value = event.target.value;
    setData((data) => ({ ...data, [name]: value }));
  };
  const onSubmitHandler = async (event) => {
    event.preventDefault();
    if (!image) {
      toast.error("Please select an image");
      return;
    }

    try {
      await addFood(data, image);
      toast.success("Food added successfully");
      setData({ name: "", description: "", category: "Pizza", price: "" });
      setImage(null);
    } catch (error) {
      toast.error("Issue on food addition");
      console.log("Add Food failed : ", error);
    }
  };

  return (
    <div className="row mx-2 mt-2">
      <div className="card col-md-4 col-lg-6">
        <form className="card-body" onSubmit={onSubmitHandler}>
          <h2 className="text-center mb-4">Add Food</h2>
          <div className="mb-3">
            <label htmlFor="image" className="form-label">
              <img
                src={preview ? preview : assests.upload}
                alt=""
                width={98}
              />
            </label>
            <input
              type="file"
              className="form-control"
              id="image"
              name="image"
              hidden
              onChange={(e) => {
                setImage(e.target.files[0]);
              }}
            />
          </div>
          <div className="mb-3">
            <label htmlFor="name" className="form-label">
              Name
            </label>
            <input
              type="text"
              className="form-control"
              id="name"
              required
              name="name"
              placeholder="Pizza ..."
              onChange={onChangeHandler}
              value={data.name}
            />
          </div>
          <div className="mb-3">
            <label htmlFor="description" className="form-label">
              Description
            </label>
            <input
              type="text"
              className="form-control"
              id="subject"
              required
              name="description"
              placeholder="Brief the dish ..."
              onChange={onChangeHandler}
              value={data.description}
            />
          </div>
          <div className="mb-3">
            <label htmlFor="category" className="form-label">
              Category
            </label>
            <select
              name="category"
              id="category"
              className="form-control"
              onChange={onChangeHandler}
              value={data.category}
            >
              <option value="Pizza">Pizza</option>
              <option value="Briyani">Briyani</option>
              <option value="Burger">Burger</option>
              <option value="Cake">Cake</option>
              <option value="Rolls">Rolls</option>
              <option value="Ice cream">Ice cream</option>
              <option value="Salads">Salads</option>
            </select>
          </div>
          <div className="mb-3">
            <label htmlFor="price" className="form-label">
              Price
            </label>
            <input
              type="number"
              className="form-control"
              id="price"
              required
              name="price"
              onChange={onChangeHandler}
              placeholder="&#8377; 200"
              value={data.price}
            />
          </div>
          <div className="d-grid">
            <button type="submit" className="btn btn-primary btn-lg">
              Save
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default AddFood;
