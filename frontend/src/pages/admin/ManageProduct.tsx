import { useEffect, useState } from "react";
import type { Product } from "../../models/Product";
import { Link } from "react-router-dom";

function ManageProduct() {
    const [loading, setLoading] = useState(true);
    
      const [products, setProducts] = useState<Product[]>([]);

      useEffect(() => {
          async function getProducts() {
            const response = await fetch("http://localhost:4444/products")
            const data = await response.json();
            setProducts(data);
            setLoading(false);
          } 
          getProducts();
        }, []);

        async function handleDelete(productId:number) {
            const response = await fetch(`http://localhost:4444/products/${productId}`, {
                method: "DELETE"
            });
            if (response.ok) {
                //setProducts(products.filter(product => product.id !== productId)); kui backend ei tagasta järelejäänud tooteid
                const data = await response.json(); // kui backend tagastab järelejäänud tooted
                setProducts(data);
            }
            
        }
      
      
      
        if (loading) {
          return <div>Loading...</div>
        }

  return (
    <div>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Price</th>
                    <th>Active</th>
                    <th>Image</th>
                    <th>Description</th>
                    <th>Stock</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
            {products.map(product =>
                <tr key={product.id}>
                    <td>{product.id}</td>
                    <td>{product.name}</td>
                    <td>{product.price}</td>
                    <td>{product.active ? "Yes" : "No"}</td>
                    <td><img src={product.image} alt={product.name} /></td>
                    <td>{product.description}</td>
                    <td>{product.stock}</td>
                    <td>
                        <Link to={`/admin/edit-product/${product.id}`}>Edit</Link>
                        <button onClick={() => handleDelete(Number(product.id))}>Delete</button>
                    </td>
                </tr>
                )}
            </tbody>
        </table>

    </div>
  )
}

export default ManageProduct