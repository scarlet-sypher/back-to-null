import React from "react";

const WelcomeMessage = () => (
  <div className="bg-gray-300 min-h-screen">
    <h1 className="text-2xl text-center p-4">This is a message</h1>

    <div className="flex justify-center">
      <p className="max-w-sm p-6 mt-10 bg-white/80 rounded-xl hover:shadow-2xl text-center text-2xl">
        This is a para
      </p>
    </div>
  </div>
);

export default WelcomeMessage;
