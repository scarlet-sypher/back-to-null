import React, { useRef, useEffect, useState } from "react";

const Timer = () => {
  const [count, setCount] = useState(0);

  const ref = useRef(null);

  useEffect(() => {
    ref.current = setInterval(() => {
      setCount((prevCount) => prevCount + 1);
    }, 1000);

    return () => {
      clearInterval(ref.current);
    };
  }, []);

  return (
    <div>
      <h1>Timer : {count}</h1>
      <button onClick={() => clearInterval(ref.current)}> stop tinmer</button>
    </div>
  );
};

export default Timer;
