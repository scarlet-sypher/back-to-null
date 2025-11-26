import React, { useState } from "react";

const MultipleInput = () => {
  const [form, setForm] = useState({
    name: "",
    age: "",
  });

  const handleChange = (event) => {
    setForm({ ...form, [event.target.name]: event.target.value });
  };

  return (
    <>
      <input
        type="text"
        placeholder="Enter name"
        value={form.name}
        onChange={handleChange}
        name="name"
      />

      <input
        type="text"
        placeholder="Enter age"
        value={form.age}
        onChange={handleChange}
        name="age"
      />

      <div>
        <h1>{form.name}</h1>
        <h1>{form.age}</h1>
      </div>
    </>
  );
};

export default MultipleInput;
