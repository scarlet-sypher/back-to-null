import React from "react";
const Test = () => (
  <div>
    <h1>this is cool</h1>
    <p>This is also working</p>

    {["i will never fall in love", "again untill i found her"].map((items) => (
      <p className="text-2xl font-mono">{items}</p>
    ))}

    <nav className="text-lg font-medium flex gap-8 text-gray-700">
      {["home", "contact", "links"].map((items) => (
        <a
          href=""
          key={items}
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

export default Test;
