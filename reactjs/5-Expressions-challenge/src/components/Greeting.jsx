import React from "react";

const name = "someone";

const date = new Date();

const Greeting = () => (
  <div>
    <h1>This is a heading hehehehehhe {name}</h1>
    <p>
      this is a paragraph and it is cool...... Today is{" "}
      {date.toLocaleDateString()}
    </p>
  </div>
);

export default Greeting;
