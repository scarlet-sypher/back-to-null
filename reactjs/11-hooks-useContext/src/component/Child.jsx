import React, { useContext } from "react";
import { Glb } from "../App";

const Child = () => {
  const { user, setUser } = useContext(Glb);

  return (
    <div>
      <h1>This is user {user}</h1>

      <button
        className="px-4 py-2 border bg-red-500 text-white font-bold text-center"
        onClick={() => setUser("Noone")}
      >
        change
      </button>
    </div>
  );
};

export default Child;
