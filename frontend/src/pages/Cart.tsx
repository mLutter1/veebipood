import { useState } from "react"
import type { Product } from "../models/Product";

function Cart() {
  const [cart, setCart] = useState<Product[]>(JSON.parse(localStorage.getItem("cart") || "[]"));

  async function pay() {
    const response = await fetch("http://localhost:4444/orders", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify(cart)
    });
    if (response.ok) {
      const data = await response.json();
      window.location.href = data.url;
    }
  }

  return (
    <div>
      {cart.map(product => (
        <div key={product.id}>
          <div>{product.name}</div>
          <div>{product.price}</div>
        </div>
      ))}

      <button onClick={pay}>Pay</button>
    </div>
  )
}

export default Cart