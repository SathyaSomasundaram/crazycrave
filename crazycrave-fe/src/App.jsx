import React from "react";
import {  Routes, Route } from "react-router-dom";
import AddFood from "./pages/AddFood/AddFood";
import ListFood from "./pages/ListFood/ListFood";
import SideBar from "./components/SideBar/SideBar";
import MenuBar from "./components/MenuBar/MenuBar";
import { ToastContainer } from "react-toastify";


const App = () => {
  return(
    <div className="d-flex" id="wrapper">
            <SideBar></SideBar>
            <div id="page-content-wrapper">
                <MenuBar></MenuBar>
                <ToastContainer/>
                <div className="container-fluid">
                    <Routes>
                      <Route index element ={<ListFood/>}></Route>
                      <Route path ='/addFood' element ={<AddFood/>}></Route>
                      <Route path ='/ListFood' element ={<ListFood/>}></Route>
                      <Route path ='/orders' element ={<AddFood/>}></Route>
                    </Routes>
                </div>
            </div>
        </div>
  )
}

export default App;