import { NavLink } from "react-router-dom"
import "../css/Menu.css"

function Menu() {
  return (
    <nav className="menu">
        <NavLink to="/">Home</NavLink>
        <NavLink to="/cart">Cart</NavLink>

        <NavLink to="/admin">Admin</NavLink>
    </nav>
  )
}

export default Menu