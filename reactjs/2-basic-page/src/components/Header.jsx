import React from "react";

const Header = () => {
  return (
    <div
      className="bg-yellow-100 flex justify-between items-center px-8 py-4 m-4 border broder-2 
    rounded-4xl border-black shadow-md backdrop-blur-md  hover:shadow-xl transition-shadow duration-300"
    >
      <h1 className="text-2xl text-gray-800 font-bold tracking-wide">
        <span className="text-indigo-600">Welcome </span>to the Somewhere
      </h1>

      <nav className="flex gap-8 font-medium text-lg text-gray-700">
        {["home", "contact", "links"].map((items) => (
          <a
            href=""
            className="hover:text-indigo-600 transition-colors duration-200
          relative
          after:content-['']
          after:absolute after:-bottom-1 after:left-0
          after:w-0 after:h-0.5 after:bg-indigo-600
          hover:after:w-full 
          after:transition-all after:duration-300"
          >
            {items.charAt(0).toUpperCase() + items.slice(1)}
          </a>
        ))}
      </nav>
    </div>
  );
};

export default Header;
