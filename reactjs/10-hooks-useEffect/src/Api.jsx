import axios from "axios";
import React from "react";
import { useState, useEffect } from "react";

const Api = () => {
  const [data, setData] = useState("");

  useEffect(() => {
    axios
      .get("link.com")
      .then((response) => {
        setData(response.data);
      })

      .catch((error) => {
        console.log("error", error);
      });
  }, []);

  return (
    <>
      <h1>user List</h1>
      {data.map((items) => {
        <p key={items.data}>{data.name}</p>;
      })}
    </>
  );
};

export default Api;
