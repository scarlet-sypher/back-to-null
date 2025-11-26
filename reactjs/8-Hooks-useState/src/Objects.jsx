import React, { useState } from "react";

const Objects = () => {
  const [anime, setAnime] = useState({
    name: "one piece",
    ep: 1149,
  });

  const handleAdd = () => {
    setAnime({ ...anime, raiting: 34 });
  };

  return (
    <>
      <ul>
        <li>{anime.name}</li>
        <li>{anime.ep}</li>
        {anime.raiting && <li>{anime.raiting}</li>}
      </ul>

      <button
        className="px-2 py-4 text-center text-white bg-green-500 font-mono"
        onClick={handleAdd}
      >
        Add
      </button>
    </>
  );
};

export default Objects;
