import React, { useState } from "react";

const Inputs = () => {
  const [text, setText] = useState("");

  const handleChange = (event) => {
    setText(event.target.value);
  };

  return (
    <>
      <input
        type="text"
        placeholder="this is question"
        value={text}
        onChange={handleChange}
        name="name"
      />

      <p>{text}</p>
    </>
  );
};

export default Inputs;
