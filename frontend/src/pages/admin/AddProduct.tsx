import { useEffect, useState } from "react"
import type { SubCategory } from "../../models/SubCategory";

type AddProductDto = {
    name:string,
    price:number,
    image:string,
    description:string,
    stock:number,
    active:boolean,
    subCategoryId: number,
}

function AddProduct() {
    const [product, setProduct] = useState<AddProductDto>({
        name:"",
        price:0,
        image:"",
        description:"",
        stock:0,
        active:false,
        subCategoryId: 0,
    });

    const [categories, setCategories] = useState<SubCategory[]>([]);

    useEffect(() => {
        async function getCategories() {
            const response = await fetch("http://localhost:4444/sub-categories");
            const json = await response.json();
            setCategories(json);
        }

        getCategories();
    }, []);

    function addProduct(){
        fetch("http://localhost:4444/products", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(product)
        })
    }

  return (
    <div>
        <label>Name</label> <br/>
        <input onChange={(e) => setProduct({...product, name: e.target.value})} type="text" /> <br/>
        <label>Price</label> <br/>
        <input onChange={(e) => setProduct({...product, price: Number(e.target.value)})} type="number" /> <br/>
        <label>Image</label> <br/>
        <input onChange={(e) => setProduct({...product, image: e.target.value})} type="text" /> <br/>
        <label>Description</label> <br/>
        <textarea onChange={(e) => setProduct({...product, description: e.target.value})}></textarea> <br/>
        <label>Stock</label> <br/>
        <input onChange={(e) => setProduct({...product, stock: Number(e.target.value)})} type="number" /> <br/>
        <label>Active</label> <br/>
        <input onChange={(e) => setProduct({...product, active: e.target.checked})} type="checkbox" /> <br/>
        <label>Sub-category</label> <br/>
        <select onChange={(e) => setProduct({...product, subCategoryId: Number(e.target.value)})}>
            <option value="">Select a sub category</option>
            {categories.map(category =>
                <option key={category.id} value={category.id}>{category.name}</option>
            )}
        </select>
        <button onClick={addProduct}>Add Product</button>
    </div>
  )
}

export default AddProduct