import { useEffect, useState } from "react";

function StudentDashboard({ studentId }) {

  const [student, setStudent] = useState(null);

  useEffect(() => {
    fetch(`http://localhost:9090/getStudent?id=${studentId}`)
      .then(res => res.json())
      .then(data => setStudent(data))
      .catch(() => alert("Error loading data ❌"));
  }, [studentId]);

  if (!student) return <h2 className="header">Loading...</h2>;

  return (
    <div className="container">
      <div className="card">
        <h2>My Profile</h2>

        <p><b>ID:</b> {student.id}</p>
        <p><b>Name:</b> {student.name}</p>
        <p><b>Email:</b> {student.email}</p>
        <p><b>Course:</b> {student.course}</p>
        <p><b>Percentage:</b> {student.percentage}</p>
      </div>
    </div>
  );
}

export default StudentDashboard;