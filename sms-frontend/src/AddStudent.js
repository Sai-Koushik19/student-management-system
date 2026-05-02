import { useState } from "react";

function AddStudent({ goBack }) {

  const [student, setStudent] = useState({
    id: "",
    name: "",
    email: "",
    course: "",
    percentage: "",
    password: ""
  });

  const handleChange = (e) => {
    setStudent({ ...student, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    const response = await fetch("http://localhost:9090/addStudent", {
      method: "POST",
      headers: {
        "Content-Type": "application/x-www-form-urlencoded"
      },
      body: `id=${student.id}&name=${student.name}&email=${student.email}&course=${student.course}&percentage=${student.percentage}&password=${student.password}`
    });

    const result = await response.text();

    if (result === "success") {
      alert("Student added ✅");
    }
  };

  return (
    <div className="container">
      <div className="card">
        <h2>Add Student</h2>

        <form onSubmit={handleSubmit}>
          <input name="id" placeholder="ID" onChange={handleChange} />
          <input name="name" placeholder="Name" onChange={handleChange} />
          <input name="email" placeholder="Email" onChange={handleChange} />
          <input name="course" placeholder="Course" onChange={handleChange} />
          <input name="percentage" placeholder="Percentage" onChange={handleChange} />
          <input name="password" placeholder="Password" onChange={handleChange} />

          <button className="btn-primary">Add</button>
        </form>

        <button className="btn-danger" onClick={goBack}>Back</button>
      </div>
    </div>
  );
}

export default AddStudent;