import { useEffect, useState } from "react";
import { useParams } from "react-router-dom"
import type { Product } from "../models/Product";

function ProductDetails() {
  const { id } = useParams<{ id: string}>();
  const [product, setProduct] = useState<Product | null>(null);


  useEffect(() => {
    async function fetchProductDetails() {
      const response = await fetch(`http://localhost:4444/products/${id}`);
      const data = await response.json();
      setProduct(data);
    }
    fetchProductDetails();
  }, [id]);
  return (
    <div>
      {product ? (
        <div>
          <h1>{product.name}</h1>
          <p>{product.description}</p>
          <p>Price: {product.price.toFixed(2)}€</p>
        </div>
      ) : (
        <p>Product not found</p>
      )}
    </div>
  )
}

export default ProductDetails