// App.tsx
import React from "react";
import { useEffect, useState } from "react";

const App = () => {
  const [message, setMessage] = useState([]);

  useEffect(() => {
    fetch("/api/hello")
      .then((res) => res.json())
      .then((data) => setMessage(data));
  }, []);

  return Object.values(message).map((item) => <h1>{item}</h1>);
};

export default App;
