import React from "react";

const Button = () => {
  const handleBtn = () => {
    console.log("aare aag!!....🔥🔥🔥🔥🔥🔥🔥");
  };

  return (
    <button className="px-2 py-4 bg-blue-600 text-center" onClick={handleBtn}>
      Click me!!...
    </button>
  );
};

export default Button;
