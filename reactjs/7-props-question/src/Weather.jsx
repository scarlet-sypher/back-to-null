import React from "react";

const Weather = ({ temp }) => {
  let message = "";

  if (temp < 15) message = "Its cold";
  else if (temp > 15 && temp < 25) message = "Its nice out there";
  else message = "its hot !!...";

  return <h1>{message}</h1>;
};

export default Weather;
