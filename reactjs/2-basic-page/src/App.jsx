import React from "react";
import Header from "./components/Header";
import Test from "./components/test";
import Footer from "./components/Footer";
import MainContent from "./components/MainContent";

const App = () => {
  return (
    <div className="flex flex-col min-h-screen bg-blue-50">
      <Header />

      <MainContent />

      <Footer />
    </div>
  );
};
export default App;
