import { NavLink } from "react-router-dom"

function AdminHome() {
  return (
    <div>
        <NavLink to="/admin/add-product">Add Product</NavLink>
        <NavLink to="/admin/manage-categories">Manage Categories</NavLink>
        <NavLink to="/admin/manage-products">Manage Products</NavLink>
    </div>
  )
}

export default AdminHome