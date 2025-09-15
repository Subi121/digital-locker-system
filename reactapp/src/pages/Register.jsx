
import React, { useState } from "react";
import { registerUser } from "../services/api";
import { useNavigate } from "react-router-dom";
import regimage from "../images/register.png";
import "./Register.css";

export default function Register() {
  const [form, setForm] = useState({
    username: "",
    email: "",
    password: "",
    role: "" // ROLE_USER or ROLE_ADMIN
  });
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const submit = async (e) => {
    e.preventDefault();
    setError("");

    try {
      const payload = {
        username: form.username,
        email: form.email,
        password: form.password,
        role: form.role,
      };

      await registerUser(payload);

      // ✅ If the registered role is admin, set a flag
      if (form.role === "ROLE_ADMIN") {
        // This flag will be used in Login.jsx to auto-redirect to /admin
        localStorage.setItem("newAdminRegistered", "true");
      }

      // Navigate to login for both User and Admin
      navigate("/login");
    } catch (err) {
      console.error(err);
      setError("Error creating user. Username or email may already exist.");
    }
  };

  return (
    <div className="register-container">
      {/* Left side image */}
      <div className="register-image">
        <img src={regimage} alt="Register Illustration" />
      </div>

      {/* Right side form */}
      <div className="register-form">
        <div className="form-box">
          <h2>Register</h2>

          {error && <div className="error-box">{error}</div>}

          <form onSubmit={submit}>
            <input
              value={form.username}
              onChange={(e) => setForm({ ...form, username: e.target.value })}
              type="text"
              placeholder="Username"
              required
            />
            <input
              value={form.email}
              onChange={(e) => setForm({ ...form, email: e.target.value })}
              type="email"
              placeholder="Email"
              required
            />
            <input
              value={form.password}
              onChange={(e) => setForm({ ...form, password: e.target.value })}
              type="password"
              placeholder="Password"
              required
            />

            {/* Role selection */}
            <select
              value={form.role}
              onChange={(e) => setForm({ ...form, role: e.target.value })}
              required
              className="role-select"
            >
              <option value="">-- Select Role --</option>
              <option value="ROLE_USER">User</option>
              <option value="ROLE_ADMIN">Admin</option>
            </select>

            <button type="submit">Register</button>
          </form>
        </div>
      </div>
    </div>
  );
}
