import './App.css'
import { Route,Routes } from 'react-router-dom';
import Home from './pages/Home';
import Cart from "./pages/Cart"
import Menu from './components/Menu';
import AdminHome from './pages/admin/AdminHome';
import AddProduct from './pages/admin/AddProduct';
import EditProduct from './pages/admin/EditProduct';
import ManageCategories from './pages/admin/ManageCategories';
import ManageProduct from './pages/admin/ManageProduct';
import Login from './pages/auth/Login';
import Signup from './pages/auth/Signup';
import Profile from './pages/auth/Profile';
import MyOrders from './pages/auth/MyOrders';
import ProductDetails from './pages/ProductDetails';
import NotFound from './pages/NotFound';

function App() {

  return (
    <>
      <Menu />
      
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/cart" element={<Cart />} />

        <Route path="/admin" element={<AdminHome />} />
        <Route path="/admin/add-product" element={<AddProduct />} />
        <Route path="/admin/edit-product/:id" element={<EditProduct />} />
        <Route path="/admin/manage-categories" element={<ManageCategories />} />
        <Route path="/admin/manage-products" element={<ManageProduct />} />
        
        <Route path="/login" element={<Login />} />
        <Route path="/signup" element={<Signup />} />
        <Route path="/profile" element={<Profile />} />
        <Route path="/my-orders" element={<MyOrders />} />
        <Route path="/products/:id" element={<ProductDetails />} />
        <Route path='*' element={<NotFound />} />
      </Routes>

    </>
  )
}

export default App
