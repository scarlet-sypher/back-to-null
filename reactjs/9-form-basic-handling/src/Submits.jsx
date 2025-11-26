import React, { useState } from "react";

const Submits = () => {
  const [form, setForm] = useState({
    name: "",
    age: "",
    email: "",
  });

  const [saveData, setSaveData] = useState(null);

  const handleChange = (event) => {
    const { name, value } = event.target;

    setForm({ ...form, [name]: value });
  };

  const handleSubmit = (event) => {
    event.preventDefault();
    console.log(form);
    setSaveData(form);
  };

  return (
    <>
      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Enter name"
          name="name"
          value={form.name}
          onChange={handleChange}
        />

        <input
          type="text"
          placeholder="Enter age"
          name="age"
          value={form.age}
          onChange={handleChange}
        />

        <input
          type="text"
          placeholder="Enter email"
          name="email"
          value={form.email}
          onChange={handleChange}
        />

        <button type="submit">Submit</button>
      </form>

      <div>
        {saveData && (
          <div>
            <h1>{saveData.name}</h1>
            <h1>{saveData.age}</h1>
            <h1>{saveData.email}</h1>
          </div>
        )}
      </div>
    </>
  );
};

export default Submits;
