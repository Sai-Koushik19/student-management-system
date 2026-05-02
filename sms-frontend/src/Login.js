import React, { useState } from "react";

function Login({ setRole }) {

  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const handleLogin = async (e) => {
    e.preventDefault();

    try {
      const response = await fetch("http://localhost:9090/login", {
        method: "POST",
        headers: {
          "Content-Type": "application/x-www-form-urlencoded"
        },
        body: `username=${username}&password=${password}`
      });

      const result = await response.text();

      if (result.startsWith("student")) {
        const id = result.split(":")[1];
        setRole({ type: "student", id: id });
      } 
      else if (result === "admin") {
        setRole({ type: "admin" });
      } 
      else {
        alert("Invalid credentials ❌");
      }

    } catch (error) {
      alert("Server error ❌");
    }
  };

  return (
    <div className="container">
      <div className="card">
        <h2>Login</h2>

        <form onSubmit={handleLogin}>
          <input
            placeholder="Username / ID"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
          />

          <input
            type="password"
            placeholder="Password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />

          <button className="btn-primary">Login</button>
        </form>
      </div>
    </div>
  );
}

export default Login;