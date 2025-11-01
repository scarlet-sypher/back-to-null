import React from "react";

const MainContent = () => (
  <main className="flex flex-col items-center justify-center">
    <h2 className="text-3xl text-center font-bold text-gray-500">
      This is Working as hell...!!....
    </h2>

    <div className="max-w-sm mt-10 p-6 border-2 border-gray-300 bg-white/80 rounded-xl text-center shadow-md flex items-center relative">
      <div className="absolute left-0 top-0 h-full w-2 bg-blue-500 rounded-l-xl"></div>

      <p className="text-xl text-gray-700 font-medium ml-4">
        This is a normal para and this is cool ehhehehehehehheehh
      </p>
    </div>
  </main>
);

export default MainContent;
