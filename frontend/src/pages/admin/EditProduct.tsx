import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import type { Product } from "../../models/Product";
import type { SubCategory } from "../../models/SubCategory";

function EditProduct() {

  const [loading, setLoading] = useState(true);

  const { id } = useParams<{ id: string}>();
  const [product, setProduct] = useState<Product>();
  const [categories, setCategories] = useState<SubCategory[]>([]);
  const navigate = useNavigate();

useEffect(() => {
    async function fetchProductDetails() {
      const response = await fetch(`http://localhost:4444/products/${id}`);
      const data = await response.json();
      setProduct(data);
      setLoading(false)
    }
    fetchProductDetails();
  }, [id]);

  useEffect(() => {
    async function getCategories() {
      const response = await fetch("http://localhost:4444/sub-categories");
      const json = await response.json();
      setCategories(json);
    }
    getCategories();
  }, []);

  async function editProduct() {
    const response = await fetch("http://localhost:4444/products", {
      method: "PUT",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify(product)
    });
    if (response.ok) {
      navigate("/admin/manage-products"); // Mine tagasi Manage-products lehele kui kõik läks hästi
    }
  }

  if (loading) {
          return <div>Loading...</div>
        }

  if (!product) {
    return <div>Product not found</div>
  }

  return (
        <div>
        <label>Name</label> <br/>
        <input value={product.name} onChange={(e) => setProduct({...product, name: e.target.value})} type="text" /> <br/>
        <label>Price</label> <br/>
        <input value={product.price} onChange={(e) => setProduct({...product, price: Number(e.target.value)})} type="number" /> <br/>
        <label>Image</label> <br/>
        <input value={product.image} onChange={(e) => setProduct({...product, image: e.target.value})} type="text" /> <br/>
        <label>Description</label> <br/>
        <textarea value={product.description} onChange={(e) => setProduct({...product, description: e.target.value})}></textarea> <br/>
        <label>Stock</label> <br/>
        <input value={product.stock} onChange={(e) => setProduct({...product, stock: Number(e.target.value)})} type="number" /> <br/>
        <label>Active</label> <br/>
        <input checked={product.active} onChange={(e) => setProduct({...product, active: e.target.checked})} type="checkbox" /> <br/>
        <label>Sub-category</label> <br/>
        <select value={product.subCategory?.id} onChange={(e) => setProduct({...product, subCategory: {id: Number(e.target.value), name: ""}})}>
            <option value="">Select a sub category</option>
            {categories.map(category =>
                <option key={category.id} value={category.id}>{category.name}</option>
            )}
        </select> <br/>
        <button onClick={editProduct}>Save changes</button>
    </div>
  )
}

export default EditProduct
