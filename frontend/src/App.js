import React, { useState, useEffect } from "react";
import LoginPage from "./components/LoginPage";
import ScoresTable from "./components/ScoresTable";
import ScoresFilter from "./components/ScoreFilter";
import CsvUploadForm from "./components/CsvUploadForm";
import { getScores} from "./apis/apis";
import {
  LogOut,
} from "lucide-react";

const App = () => {
  const [isLoggedIn, setIsLoggedIn] = useState(false);
  const [userRole, setUserRole] = useState(null);

  // State for storing the scores data, pagination info, and filters.
  const [scores, setScores] = useState([]);
  const [pageInfo, setPageInfo] = useState({
    page: 0,
    size: 25,
    totalElements: 0,
    totalPages: 0,
  });
  const [selectedPlayerId, setSelectedPlayerId] = useState(null);
  const [selectedCourseId, setSelectedCourseId] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const handleLogin = (username, role) => {
    setIsLoggedIn(true);
    setUserRole(role);
    console.log(`User logged in: ${username} with role: ${role}`);
  };

  // Handles the logout logic.
  const handleLogout = () => {
    setIsLoggedIn(false);
    setUserRole(null);
    setScores([]);
  };

  // useEffect hook to fetch scores whenever the page, size, or filters change.
  useEffect(() => {
    // Only fetch scores if the user is logged in.
    if (!isLoggedIn) return;

    const fetchScores = async () => {
      setLoading(true);
      setError("");
      try {
        const params = new URLSearchParams({
          page: Number(pageInfo.page) || 0,
          size: pageInfo.size,
        });
        if (selectedPlayerId) {
          params.append("playerId", selectedPlayerId);
        }
        if (selectedCourseId) {
          params.append("courseId", selectedCourseId);
        }
        // Add the X-User-Role header to the fetch call.
        const data = await getScores(params, userRole);

        setScores(data.content);
        setPageInfo((prev) => ({
          ...prev,
          ...data.page,
          totalPages: data.page.totalPages > 0 ? data.page.totalPages : 1,
        }));
      } catch (e) {
        setError(
          "Failed to fetch scores. Please check the backend API is running."
        );
        console.error("Error fetching scores:", e);
      } finally {
        setLoading(false);
      }
    };
    fetchScores();
  }, [
    pageInfo.page,
    pageInfo.size,
    selectedPlayerId,
    selectedCourseId,
    isLoggedIn,
    userRole,
  ]);

  // Handlers for pagination.
  const handlePreviousPage = () => {
    if (Number(pageInfo.page) > 0) {
      setPageInfo((prev) => ({ ...prev, page: prev.page - 1 }));
    }
  };

  const handleNextPage = () => {
    if (Number(pageInfo.page) < Number(pageInfo.totalPages) - 1) {
      setPageInfo((prev) => ({ ...prev, page: prev.page + 1 }));
    }
  };

  // Handler for filter changes from the ScoresFilter component.
  const handleFilterChange = (type, value) => {
    setPageInfo((prev) => ({ ...prev, page: 0 }));

    if (type === "player") {
      setSelectedPlayerId(value || null);
    } else if (type === "course") {
      setSelectedCourseId(value || null);
    }
  };

  // Render the login page if the user is not logged in.
  if (!isLoggedIn) {
    return <LoginPage onLogin={handleLogin} />;
  }

  // Main layout for the entire application.
  return (
    <div className="font-sans bg-gray-100 min-h-screen antialiased flex flex-col items-center p-4">
      <style>{`
                @import url('https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap');
                body {
                    font-family: 'Inter', sans-serif;
                }
            `}</style>
      <div className="container mx-auto max-w-7xl w-full space-y-6">
        <header className="flex flex-col md:flex-row justify-between items-center p-8 bg-white rounded-xl shadow-lg">
          <h1 className="text-4xl font-extrabold text-gray-900 leading-tight mb-4 md:mb-0">
            DSR Golf Tracker
          </h1>
          <div className="flex items-center space-x-4">
            {/* Conditionally render the upload form based on the user's role */}
            {userRole === "admin" && (
              <CsvUploadForm
                onUploadSuccess={() =>
                  setPageInfo((prev) => ({ ...prev, page: 0 }))
                }
                userRole={userRole}
              />
            )}
            <button
              onClick={handleLogout}
              className="flex items-center px-4 py-2 border border-gray-300 text-sm font-medium rounded-full text-gray-700 bg-white hover:bg-gray-100 transition-colors"
            >
              <LogOut className="mr-2 h-5 w-5" /> Logout
            </button>
          </div>
        </header>
        <ScoresFilter onFilterChange={handleFilterChange} userRole={userRole} />
        <ScoresTable
          scores={scores}
          loading={loading}
          error={error}
          pageInfo={pageInfo}
          handlePreviousPage={handlePreviousPage}
          handleNextPage={handleNextPage}
        />
      </div>
    </div>
  );
};

export default App;
