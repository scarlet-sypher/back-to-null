import React, { useState } from "react";

const Arrays = () => {
  const [anime, setAnime] = useState(["one piece", "bleach", "naruto"]);

  const handleAdd = () => {
    setAnime([...anime, "My hero academia"]);
  };

  const handleRemove = (value) => {
    setAnime(anime.filter((item) => item !== value));
  };

  const handleReplace = (value) => {
    setAnime(anime.map((item) => (item === value ? "jjk" : item)));
  };

  return (
    <>
      <ul>
        {anime.map((value, index) => (
          <li
            key={index}
            className={`font-bold ${
              value.length >= 6 ? "text-orange-500" : "text-green-500"
            }`}
          >
            {value}
          </li>
        ))}
      </ul>
      <button
        className="px-2 py-4 bg-gray-300 text-white font-bold text-center border-2"
        onClick={handleAdd}
      >
        Add
      </button>

      {anime.map((value, index) => (
        <button
          key={index}
          className="px-2 py-4 bg-red-500 text-white font-bold text-center font-mono mx-4"
          onClick={() => {
            handleRemove(value);
          }}
        >
          Remove {value}
        </button>
      ))}

      {anime.map((value, index) => (
        <button
          key={index}
          className="px-2 py-4 bg-blue-500 text-white font-bold text-center font-mono mx-4"
          onClick={() => {
            handleReplace(value);
          }}
        >
          Replace {value}
        </button>
      ))}
    </>
  );
};

export default Arrays;
