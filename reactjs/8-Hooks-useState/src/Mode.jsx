import React, { useState } from "react";

const Mode = () => {
  const [mode, setMode] = useState(true);

  const handleMode = () => {
    setMode(!mode);
  };

  return (
    <div
      className={`min-h-screen ${
        mode ? "bg-green-500" : "bg-black"
      } flex justify-center items-center`}
    >
      <button
        className="px-4 py-2 bg-yellow-500 text-white font-blod font-mono text-center rounded-lg"
        onClick={handleMode}
      >
        {mode ? "light" : "dark"}
      </button>
    </div>
  );
};

export default Mode;
