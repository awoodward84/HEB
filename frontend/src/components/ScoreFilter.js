import { getPlayers, getCourses } from "../apis/apis";
import { useState, useEffect } from "react";

const ScoresFilter = ({ onFilterChange, userRole }) => {
  const [players, setPlayers] = useState([]);
  const [courses, setCourses] = useState([]);
  const [loadingPlayers, setLoadingPlayers] = useState(false);
  const [loadingCourses, setLoadingCourses] = useState(false);
  const [playerSearchTerm, setPlayerSearchTerm] = useState("");
  const [courseSearchTerm, setCourseSearchTerm] = useState("");

  useEffect(() => {
    const fetchPlayers = async () => {
      setLoadingPlayers(true);
      try {
        const data = await getPlayers(userRole, playerSearchTerm);
        setPlayers(data.content);
      } catch (e) {
        console.error("Error fetching players:", e);
      } finally {
        setLoadingPlayers(false);
      }
    };

    const fetchCourses = async () => {
      setLoadingCourses(true);
      try {
        const data = await getCourses(userRole, courseSearchTerm);
        setCourses(data.content);
      } catch (e) {
        console.error("Error fetching courses:", e);
      } finally {
        setLoadingCourses(false);
      }
    };

    const playerTimer = setTimeout(() => {
      fetchPlayers();
    }, 500);
    const courseTimer = setTimeout(() => {
      fetchCourses();
    }, 500);

    return () => {
      clearTimeout(playerTimer);
      clearTimeout(courseTimer);
    };
  }, [playerSearchTerm, courseSearchTerm, userRole]);

  return (
    <div className="bg-white p-6 rounded-xl shadow-lg mb-6 w-full">
      <h2 className="text-2xl font-bold mb-4 text-gray-800">Filter Scores</h2>
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <div>
          <label
            htmlFor="player-select"
            className="block text-sm font-medium text-gray-700 mb-1"
          >
            Filter by Player
          </label>
          <select
            id="player-select"
            onChange={(e) => onFilterChange("player", e.target.value)}
            className="mt-2 block w-full pl-3 pr-10 py-2 text-base border-gray-300 focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm rounded-md"
          >
            <option value="">-- All Players --</option>
            {loadingPlayers ? (
              <option disabled>Loading...</option>
            ) : (
              players.map((player) => (
                <option key={player.id} value={player.id}>
                  {player.name}
                </option>
              ))
            )}
          </select>
        </div>

        <div>
          <label
            htmlFor="course-select"
            className="block text-sm font-medium text-gray-700 mb-1"
          >
            Filter by Course
          </label>
          <select
            id="course-select"
            onChange={(e) => onFilterChange("course", e.target.value)}
            className="mt-2 block w-full pl-3 pr-10 py-2 text-base border-gray-300 focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm rounded-md"
          >
            <option value="">-- All Courses --</option>
            {loadingCourses ? (
              <option disabled>Loading...</option>
            ) : (
              courses.map((course) => (
                <option key={course.id} value={course.id}>
                  {course.name}
                </option>
              ))
            )}
          </select>
        </div>
      </div>
    </div>
  );
};
export default ScoresFilter;
