import React from "react";

const Mor = () => (
  <div>
    <h1>Good morning</h1>
  </div>
);

const Night = () => (
  <div>
    <h1>Good night baby</h1>
  </div>
);

const Greeting = (props) => {
  if (props.time === "morning") <Mor />;
  else <Night />;
};

export default Greeting;
