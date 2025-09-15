import React from "react";
import { Link, useNavigate } from "react-router-dom";
import "./Navbar.css";

export default function Navbar() {
  let user = null;
  try {
    user = JSON.parse(localStorage.getItem("dl_user") || "null");
  } catch {
    user = null;
  }

  const navigate = useNavigate();

  const logout = () => {
    const confirmLogout = window.confirm("Are you sure you want to log out?");
    if (!confirmLogout) return;

    localStorage.removeItem("dl_user");
    localStorage.removeItem("accessToken");
    localStorage.removeItem("refreshToken");
    navigate("/login");
  };

  return (
    <nav className="navbar">
      <div className="navbar-container">
        {/* Left side - Branding */}
        <div className="navbar-brand">
          <Link to="/">DigitalLocker</Link>
        </div>

        {/* Center - Links */}
        <div className="navbar-links">
          <Link to="/about">About Us</Link>
          <Link to="/documents">Documents</Link>
          <Link to="/services">Services</Link>
        
        </div>

        {/* Right side - Auth */}
        <div className="navbar-auth">
          {user ? (
            <>
              <span className="username">👤 {user.username}</span>
              <button
                onClick={() => navigate("/upload")}
                className="btn upload-btn"
              >
                Upload
              </button>
              {user.role === "ROLE_ADMIN" && <Link to="/admin">Admin</Link>}
              <button onClick={logout} className="btn logout-btn">
                Logout
              </button>
            </>
          ) : (
            <>
              <Link to="/login">Login</Link>
              <Link to="/register">Sign up</Link>
            </>
          )}
        </div>
      </div>
    </nav>
  );
}


// import React from "react";
// import { Link, useNavigate } from "react-router-dom";
// import "./Navbar.css";

// export default function Navbar() {
//   let user = null;
//   try {
//     user = JSON.parse(localStorage.getItem("dl_user") || "null");
//   } catch {
//     user = null;
//   }

//   const navigate = useNavigate();

//   const logout = () => {
//     localStorage.removeItem("dl_user");
//     localStorage.removeItem("accessToken");
//     localStorage.removeItem("refreshToken");
//     navigate("/login");
//   };

//   return (
//     <nav className="navbar">
//       <div className="navbar-container">
//         {/* Left side - Branding */}
//         <div className="navbar-brand">
//           <Link to="/">DigitalLocker</Link>
//         </div>

//         {/* Center - Links */}
//         <div className="navbar-links">
//           <Link to="/about">About Us</Link>
//           <Link to="/documents">Documents</Link>
//           <Link to="/services">Services</Link>
//           <Link to="/contact">Contact</Link>
//         </div>

//         {/* Right side - Auth */}
//         <div className="navbar-auth">
//           {user ? (
//             <>
//               <span className="username">👤 {user.username}</span>
//               <button
//                 onClick={() => navigate("/upload")}
//                 className="btn upload-btn"
//               >
//                 Upload
//               </button>
//               {user.role === "ROLE_ADMIN" && <Link to="/admin">Admin</Link>}
//               <button onClick={logout} className="btn logout-btn">
//                 Logout
//               </button>
//             </>
//           ) : (
//             <>
//               <Link to="/login">Login</Link>
//               <Link to="/register">Sign up</Link>
//             </>
//           )}
//         </div>
//       </div>
//     </nav>
//   );
// }



// import React from "react";
// import { Link, useNavigate } from "react-router-dom";
// import "./Navbar.css"; // Import CSS

// export default function Navbar() {
//   let user = null;
//   try {
//     user = JSON.parse(localStorage.getItem("dl_user") || "null");
//   } catch {
//     user = null;
//   }

//   const navigate = useNavigate();

//   // const logout = () => {
//   //   localStorage.removeItem("dl_user");
//   //   navigate("/login");
//   // };
// const logout = () => {
//   localStorage.removeItem("dl_user");
//   localStorage.removeItem("accessToken");
//   localStorage.removeItem("refreshToken");
//   navigate("/login");
// };

//   return (
//     <nav className="navbar">
//       <div className="navbar-container">
//         {/* Left side - Branding */}
//         <div className="navbar-brand">
//           <Link to="/">DigitalLocker</Link>
//         </div>

//         {/* Center - Links */}
//         <div className="navbar-links">
//           <Link to="/about">About Us</Link>
         

//           <Link to="/documents">Documents</Link>
//           <Link to="/services">Services</Link>
         
//           <Link to="/contact">Contact</Link>
//         </div>

//         {/* Right side - Auth */}
//         <div className="navbar-auth">
//           {user ? (
//             <>
//               <span className="username">{user.username}</span>
//               <button
//                 onClick={() => navigate("/upload")}
//                 className="btn upload-btn"
//               >
//                 Upload
//               </button>
//               {user.role === "ROLE_ADMIN" && (
//                 <Link to="/admin">Admin</Link>
//               )}
//               <button onClick={logout} className="btn logout-btn">
//                 Logout
//               </button>
//             </>
//           ) : (
//             <>
//               <Link to="/login">Login</Link>
//               <Link to="/register">Sign up</Link>
//             </>
//           )}
//         </div>
//       </div>
//     </nav>
//   );
// }
