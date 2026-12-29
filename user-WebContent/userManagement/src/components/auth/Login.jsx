import React, { useState } from "react";
import "./authView/Login.css";

function Login({ onRegister }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const handleLogin = (e) => {
    e.preventDefault();

    if (!email || !password) {
      alert("Please enter email and password");
      return;
    }

    alert("Login button clicked!");
  };

  return (
    <>
      <div className="login-container">
        <div className="login-box">
          <h1>Welcome To Login</h1>
          <p>Please login to your account</p>

          <form onSubmit={handleLogin}>
            <div className="input-group">
              <label>Email Address</label>
              <input
                type="email"
                value={email}
                onchange={(e) => setEmail(e.target.value)}
                required
              />
              <label>Password</label>
              <input
                type="password"
                value={password}
                onchange={(e) => setPassword(e.target.value)}
                required
              />
            </div>
            <button type="submit">Login</button>
          </form>

          <p className="register-text">
            Don't have an account?{" "}
            <a
              href="#"
              onClick={(e) => {
                e.preventDefault();
                onRegister();
              }}
            >
              Register
            </a>
          </p>
        </div>
      </div>
    </>
  );
}

export default Login;
