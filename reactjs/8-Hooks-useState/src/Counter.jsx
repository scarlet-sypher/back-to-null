import React, { useState } from "react";

const Counter = () => {
  const [count, setCount] = useState(0);

  const handleCount = () => {
    setCount(count + 1);
  };

  const handleDesc = () => {
    setCount(count - 1);
  };

  return (
    <>
      <h1 className="text-6xl ">{count}</h1>

      <button
        className="px-2 py-4 text-white font-mono text-center bg-orange-400"
        onClick={handleCount}
      >
        Increase
      </button>

      <button
        className="px-2 py-4 text-white font-mono text-center bg-sky-400"
        onClick={handleDesc}
      >
        dec
      </button>
    </>
  );
};

export default Counter;
