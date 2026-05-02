import { useEffect, useState } from "react";

function ViewStudents({ goBack }) {

  const [students, setStudents] = useState([]);
  const [editStudent, setEditStudent] = useState(null);

  const loadStudents = () => {
    fetch("http://localhost:9090/getStudents")
      .then(res => res.json())
      .then(data => setStudents(data));
  };

  useEffect(() => {
    loadStudents();
  }, []);

  const handleDelete = async (id) => {

    if (!window.confirm("Delete this student?")) return;

    const response = await fetch("http://localhost:9090/deleteStudent", {
      method: "POST",
      headers: { "Content-Type": "application/x-www-form-urlencoded" },
      body: `id=${id}`
    });

    const result = await response.text();

    if (result === "deleted") {
      setStudents(students.filter(s => s.id !== id));
    }
  };

  const handleUpdate = async () => {

    const response = await fetch("http://localhost:9090/updateStudent", {
      method: "POST",
      headers: { "Content-Type": "application/x-www-form-urlencoded" },
      body: `id=${editStudent.id}&name=${editStudent.name}&email=${editStudent.email}&course=${editStudent.course}&percentage=${editStudent.percentage}&password=${editStudent.password}`
    });

    const result = await response.text();

    if (result === "updated") {
      setEditStudent(null);
      loadStudents();
    }
  };

  return (
    <div>
      <h2 className="header">Students List</h2>

      <table className="table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Course</th>
            <th>Percentage</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {students.map((s) => (
            <tr key={s.id}>
              <td>{s.id}</td>
              <td>{s.name}</td>
              <td>{s.email}</td>
              <td>{s.course}</td>
              <td>{s.percentage}</td>
              <td>
                <button className="btn-success" onClick={() => setEditStudent(s)}>Edit</button>
                <button className="btn-danger" onClick={() => handleDelete(s.id)}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {editStudent && (
        <div className="card" style={{ margin: "20px auto", width: "300px" }}>
          <h3>Edit Student</h3>

          <input value={editStudent.name}
            onChange={e => setEditStudent({...editStudent, name: e.target.value})} />

          <input value={editStudent.email}
            onChange={e => setEditStudent({...editStudent, email: e.target.value})} />

          <input value={editStudent.course}
            onChange={e => setEditStudent({...editStudent, course: e.target.value})} />

          <input value={editStudent.percentage}
            onChange={e => setEditStudent({...editStudent, percentage: e.target.value})} />

          <input value={editStudent.password}
            onChange={e => setEditStudent({...editStudent, password: e.target.value})} />

          <button className="btn-primary" onClick={handleUpdate}>Update</button>
        </div>
      )}

      <div style={{ textAlign: "center" }}>
        <button className="btn-primary" onClick={goBack}>Back</button>
      </div>
    </div>
  );
}

export default ViewStudents;