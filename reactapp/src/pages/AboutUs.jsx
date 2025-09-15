
import React from "react";
import { useNavigate } from "react-router-dom";

export default function AboutUs() {
  const navigate = useNavigate();

  return (
    <div className="relative flex flex-col items-center justify-center min-h-[calc(100vh-160px)] bg-gradient-to-br from-purple-50 via-white to-purple-100 text-gray-800 px-6 overflow-hidden">
      
      {/* Top Wave */}
      <div className="absolute top-0 left-0 w-full overflow-hidden leading-none">
        <svg
          className="relative block w-full h-28"
          xmlns="http://www.w3.org/2000/svg"
          preserveAspectRatio="none"
          viewBox="0 0 1440 320"
        >
          <defs>
            <linearGradient id="topGradient" x1="0%" y1="0%" x2="100%" y2="0%">
              <stop offset="0%" stopColor="#7C3AED" />   {/* purple-600 */}
              <stop offset="50%" stopColor="#6366F1" /> {/* indigo-500 */}
              <stop offset="100%" stopColor="#3B82F6" /> {/* blue-500 */}
            </linearGradient>
          </defs>
          <path
            fill="url(#topGradient)"
            d="M0,64L40,85.3C80,107,160,149,240,160C320,171,400,149,480,128C560,107,640,85,720,101.3C800,117,880,171,960,181.3C1040,192,1120,160,1200,144C1280,128,1360,128,1400,128L1440,128L1440,0L0,0Z"
          ></path>
        </svg>
      </div>

      {/* Content */}
      <div className="relative max-w-4xl text-center z-10">
        <h2 className="text-6xl font-extrabold mb-6 text-black drop-shadow-md">
          About Our Digital Locker
        </h2>

        <p className="text-2xl text-gray-700 leading-relaxed mb-12">
          Welcome to{" "}
          <span className="font-bold text-purple-600">Digital Locker</span> – 
          your next-gen solution for{" "}
          <span className="font-semibold text-purple-500">secure cloud storage</span>. 
          With <span className="font-semibold text-purple-700">bank-grade encryption</span> 
          and instant access, your files are{" "}
          <span className="font-semibold text-purple-800">safe, organized, and accessible</span> 
          from anywhere in the world. 🚀
        </p>

        {/* Feature Cards */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-8 mb-12">
          <div className="bg-gradient-to-br from-purple-500 to-indigo-500 text-white rounded-xl p-6 shadow-lg hover:scale-105 transition duration-300">
            <h3 className="text-2xl font-bold mb-3">🔒 Security First</h3>
            <p className="text-base">Your data stays safe with top-notch encryption.</p>
          </div>
          <div className="bg-gradient-to-br from-purple-600 to-blue-500 text-white rounded-xl p-6 shadow-lg hover:scale-105 transition duration-300">
            <h3 className="text-2xl font-bold mb-3">📂 Easy Upload</h3>
            <p className="text-base">Upload & organize your documents in seconds.</p>
          </div>
          <div className="bg-gradient-to-br from-indigo-600 to-purple-700 text-white rounded-xl p-6 shadow-lg hover:scale-105 transition duration-300">
            <h3 className="text-2xl font-bold mb-3">🌍 Access Anywhere</h3>
            <p className="text-base">Retrieve files anytime from any device.</p>
          </div>
        </div>

        {/* CTA Button */}
        <button
          onClick={() => navigate("/services")}
          className="relative group px-12 py-4 text-2xl font-bold text-purple-700 bg-white border-2 border-purple-700 rounded-full shadow-lg overflow-hidden transition-all duration-500 hover:bg-gradient-to-r hover:from-purple-600 hover:to-blue-500 hover:text-white"
        >
          <span className="relative z-10">✨ Let’s Explore the App’s Services</span>
          <div className="absolute inset-0 opacity-0 group-hover:opacity-100 transition-opacity duration-500"></div>
        </button>
      </div>

      {/* Bottom Wave */}
      <div className="absolute bottom-0 left-0 w-full overflow-hidden leading-none rotate-180">
        <svg
          className="relative block w-full h-28"
          xmlns="http://www.w3.org/2000/svg"
          preserveAspectRatio="none"
          viewBox="0 0 1440 320"
        >
          <defs>
            <linearGradient id="bottomGradient" x1="0%" y1="0%" x2="100%" y2="0%">
              <stop offset="0%" stopColor="#3B82F6" />  {/* blue-500 */}
              <stop offset="50%" stopColor="#6366F1" /> {/* indigo-500 */}
              <stop offset="100%" stopColor="#7C3AED" /> {/* purple-600 */}
            </linearGradient>
          </defs>
          <path
            fill="url(#bottomGradient)"
            d="M0,64L40,85.3C80,107,160,149,240,160C320,171,400,149,480,128C560,107,640,85,720,101.3C800,117,880,171,960,181.3C1040,192,1120,160,1200,144C1280,128,1360,128,1400,128L1440,128L1440,0L0,0Z"
          ></path>
        </svg>
      </div>
    </div>
  );
}
