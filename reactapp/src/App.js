
import React from "react";
import { Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar";
import Footer from "./components/Footer";

import Home from "./pages/Home";
import Login from "./pages/Login";
import  AboutUs  from "./pages/AboutUs";
import Admin from "./pages/Admin";
import Services from "./pages/Services";
import ContactUs from "./pages/ContactUs";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";
import Documents from "./pages/Documents";
import Upload from "./pages/Upload";
import DocumentDetails from "./pages/DocumentDetails";
// import AdminDashboard from "./pages/AdminDashboard";
import ActivityLogs from "./pages/ActivityLogs";
import Profile from "./pages/Profile";
import NotFound from "./pages/NotFound";
import PrivateRoute from "./components/PrivateRoute";

export default function App() {
  return (
    <div className="min-h-screen flex flex-col">
      <Navbar />
      <main className="flex-1 container mx-auto px-4 py-8">
        <Routes>
          <Route path="/" element={<Home />} />
        
          <Route path="/register" element={<Register />} />
            <Route path="/login" element={<Login />} />

 <Route path="/about" element={<AboutUs />} />
        <Route path="/services" element={<Services />} />
        <Route path="/contact" element={<ContactUs />} />
          <Route element={<PrivateRoute />}>
            {/* <Route path="/dashboard" element={<Dashboard />} /> */}
             {<Route path="/upload" element={<Upload />} /> }
            <Route path="/documents" element={<Documents />} />
            <Route path="/documentsfetch/:id" element={<DocumentDetails />} />
         
            <Route path="/profile" element={<Profile />} />
            <Route path="/activity-logs" element={<ActivityLogs />} />
          </Route>

          <Route path="/admin" element={<Admin />} />
          <Route path="*" element={<NotFound />} />
        </Routes>
      </main>
      <Footer />
    </div>
  );
}
