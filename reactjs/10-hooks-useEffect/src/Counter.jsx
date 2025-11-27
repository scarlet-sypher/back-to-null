import React from "react";
import { useEffect } from "react";
import { useState } from "react";

const Counter = () => {
  const [value, setValue] = useState(0);

  const handleClick = () => {
    setValue(value + 1);
  };

  useEffect(() => {
    document.title = `Increment ${value}`;
  }, [value]);
  return (
    <div>
      <h1>this is working</h1>

      <h1>{value}</h1>

      <button
        className="px-4 py-2 rounded-xl text-center font-bold text-white"
        onClick={handleClick}
      >
        +
      </button>
    </div>
  );
};

export default Counter;
