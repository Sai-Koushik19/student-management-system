import { useState } from "react";
import Login from "./Login";
import AdminDashboard from "./AdminDashboard";
import StudentDashboard from "./StudentDashboard";

function App() {

  const [role, setRole] = useState(null);

  if (role?.type === "admin") {
    return <AdminDashboard />;
  } 
  else if (role?.type === "student") {
    return <StudentDashboard studentId={role.id} />;
  } 
  else {
    return <Login setRole={setRole} />;
  }
}

export default App;