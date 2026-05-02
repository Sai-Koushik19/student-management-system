import { useState } from "react";
import AddStudent from "./AddStudent";
import ViewStudents from "./ViewStudents";

function AdminDashboard() {

  const [page, setPage] = useState("home");

  // 🔹 Navigation (NO CHANGE)
  if (page === "add") return <AddStudent goBack={() => setPage("home")} />;
  if (page === "view") return <ViewStudents goBack={() => setPage("home")} />;

  return (
    <div className="container">
      <div className="card">

        <h2>Admin Dashboard</h2>

        <button 
          className="btn-primary"
          onClick={() => setPage("add")}
        >
          Add Student
        </button>

        <button 
          className="btn-success"
          onClick={() => setPage("view")}
        >
          View Students
        </button>

      </div>
    </div>
  );
}

export default AdminDashboard;