//rfce
import { useEffect, useState } from 'react'
import type { Product } from '../models/Product';
import type { SubCategory } from '../models/SubCategory';
import { Link } from 'react-router-dom';

function Home() {
      // const [count, setCount] = useState(0)
  const [loading, setLoading] = useState(true);

  const [products, setProducts] = useState<Product[]>([]);

  const [categories, setCategories] = useState<SubCategory[]>([]);

  //uef
  useEffect(() => {
    async function getCategories() {
      const response = await fetch("http://localhost:4444/sub-categories")
      const data = await response.json();
      setCategories(data);
    } 
    getCategories();
  }, []);

  useEffect(() => {
    async function getProducts() {
      const response = await fetch("http://localhost:4444/products")
      const data = await response.json();
      setProducts(data);
      setLoading(false);
    } 
    getProducts();
  }, []);
  
  function addtoCart(product: Product){
    const cart = JSON.parse(localStorage.getItem("cart") || "[]");
    cart.push(product);
    localStorage.setItem("cart", JSON.stringify(cart));
  }



  if (loading) {
    return <div>Loading...</div>
  }

  return (
    <div>
        {/* <button disabled={count === 0} onClick={() => setCount(count - 1)}>-</button>
      <span>{count}</span>
      <button onClick={() => setCount(count + 1)}>+</button> */}
      {categories.map(category =>
          <button>{category.name}</button>
      )}

      {products.map(product =>
        <div>
          <div>{product.name}</div>
          <div>{product.price}</div>
          <Link to={`/products/${product.id}`}>
          View Details
          </Link>
          <button onClick={() => addtoCart(product)}>Add to cart</button>
        </div>
      )}
    </div>
  )
}

export default Home