import { useState } from "react";
import "./App.css";
import Login from "./components/auth/Login";
import Register from "./components/auth/Registration";

function App() {
  const [isLogin, setIsLogin] = useState(true);

  return (
    <div>
      {isLogin ? <Login onRegister={() => setIsLogin(false)} /> : <Register />}
    </div>
  );
}
export default App;
