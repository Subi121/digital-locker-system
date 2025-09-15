
// import React, { useState } from "react";
// import { useNavigate } from "react-router-dom";
// import { loginUser } from "../services/api";
// import loginImage from "../images/login.png"; 
// import "./Login.css"; //connect CSS

// export default function Login() {
//   const [form, setForm] = useState({ usernameOrEmail: "", password: "" });
//   const [error, setError] = useState("");
//   const navigate = useNavigate();

//   const handleChange = (e) => {
//     setForm({ ...form, [e.target.name]: e.target.value });
//   };

//   const handleSubmit = async (e) => {
//     e.preventDefault();
//     setError("");

//     try {
//       const res = await loginUser(form);
//       const { accessToken, refreshToken, username, role } = res.data;

//       // Save tokens
//       localStorage.setItem("accessToken", accessToken);
//       localStorage.setItem("refreshToken", refreshToken);

//       // Save user object for Navbar
//       localStorage.setItem(
//         "dl_user",
//         JSON.stringify({
//           username: username || form.usernameOrEmail, 
//           role: role || "ROLE_USER",
//         })
//       );

//       alert("✅ Login Successful!");
//       navigate("/upload");
//     } catch (err) {
//       console.error(err);
//       setError("Invalid username/email or password");
//     }
//   };

//   return (
//     <div className="login-container">
//       {/* Left side image */}
//       <div className="login-image">
//         <img src={loginImage} alt="Login Illustration" />
//       </div>

//       {/* Right side form */}
//       <div className="login-form">
//         <div className="form-box">
//           <h2>Welcome Back</h2>
//           <p className="subtitle">Securely access your Digital Locker</p>

//           {error && <div className="error-box">{error}</div>}

//           <form onSubmit={handleSubmit}>
//             <input
//               type="text"
//               name="usernameOrEmail"
//               value={form.usernameOrEmail}
//               onChange={handleChange}
//               placeholder="Username or Email"
//               required
//             />

//             <input
//               type="password"
//               name="password"
//               value={form.password}
//               onChange={handleChange}
//               placeholder="Password"
//               required
//             />

//             <button type="submit">Login</button>
//           </form>

//           <div className="login-footer">
//             <p>
//               Don’t have an account? <a href="/register">Register</a>
//             </p>
//           </div>
//         </div>
//       </div>
//     </div>
//   );
// }
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { loginUser } from "../services/api";
import loginImage from "../images/login.png"; 
import "./Login.css"; //connect CSS

export default function Login() {
  const [form, setForm] = useState({ usernameOrEmail: "", password: "" });
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    try {
      const res = await loginUser(form);
      const { accessToken, refreshToken, username, role } = res.data;

      // Save tokens
      localStorage.setItem("accessToken", accessToken);
      localStorage.setItem("refreshToken", refreshToken);

      // Save user object for Navbar
      localStorage.setItem(
        "dl_user",
        JSON.stringify({
          username: username || form.usernameOrEmail, 
          role: role || "ROLE_ADMIN",
        })
      );

      alert("✅ Login Successful!");

      // inside handleSubmit after successful login
const newAdmin = localStorage.getItem("newAdminRegistered");

if (role === "ROLE_ADMIN") {
  if (newAdmin === "true") {
    localStorage.removeItem("newAdminRegistered");
    navigate("/admin");
  } else {
    navigate("/admin");
  }
} else {
  navigate("/upload");
}

      // // Navigate based on role
      // if(role === "ROLE_ADMIN") {
      //   navigate("/admin");
      // } else {
      //   navigate("/upload");
      // }

    } catch (err) {
      console.error(err);
      setError("Invalid username/email or password");
    }
  };

  return (
    <div className="login-container">
      {/* Left side image */}
      <div className="login-image">
        <img src={loginImage} alt="Login Illustration" />
      </div>

      {/* Right side form */}
      <div className="login-form">
        <div className="form-box">
          <h2>Welcome Back</h2>
          <p className="subtitle">Securely access your Digital Locker</p>

          {error && <div className="error-box">{error}</div>}

          <form onSubmit={handleSubmit}>
            <input
              type="text"
              name="usernameOrEmail"
              value={form.usernameOrEmail}
              onChange={handleChange}
              placeholder="Username or Email"
              required
            />

            <input
              type="password"
              name="password"
              value={form.password}
              onChange={handleChange}
              placeholder="Password"
              required
            />

            <button type="submit">Login</button>
          </form>

          <div className="login-footer">
            <p>
              Don’t have an account? <a href="/register">Register</a>
            </p>
          </div>
        </div>
      </div>
    </div>
  );
}

