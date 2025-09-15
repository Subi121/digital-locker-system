// import React from "react";
// import { Navigate, Outlet } from "react-router-dom";

// export default function PrivateRoute() {
//   const user = JSON.parse(localStorage.getItem("dl_user") || "null");
//   if (!user) return <Navigate to="/login" replace />;
//   return <Outlet />;
// }
// import React from "react";
// import { Navigate, Outlet } from "react-router-dom";
// import { getUserFromStorage } from "../utils/storage";

// export default function PrivateRoute() {
//   const user = getUserFromStorage();
//   if (!user) return <Navigate to="/login" replace />;
//   return <Outlet />;
// }

// import React from "react";
// import { Navigate, Outlet } from "react-router-dom";

// export default function PrivateRoute() {
//   let user = null;
//   try {
//     user = JSON.parse(localStorage.getItem("dl_user") || "null");
//   } catch {
//     user = null;
//   }

//   if (!user) return <Navigate to="/login" replace />;

//   return <Outlet />;
// }
import React from "react";
import { Navigate, Outlet } from "react-router-dom";

export default function PrivateRoute() {
  const token = localStorage.getItem("accessToken");

  if (!token) return <Navigate to="/login" replace />;

  return <Outlet />;
}
