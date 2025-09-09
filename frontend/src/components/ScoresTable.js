import {
  ChevronLeft,
  ChevronRight,
} from "lucide-react";

// Component for the score display table.
const ScoresTable = ({
  scores,
  loading,
  error,
  pageInfo,
  handlePreviousPage,
  handleNextPage,
}) => {
  let start = 0;
  let end = 0;
  if (scores.length > 0) {
    start = Number(pageInfo.page) * Number(pageInfo.size) + 1;
    end = start + scores.length - 1;
  }
  const totalElements = Number(pageInfo.totalElements);

  return (
    <div className="bg-white p-6 rounded-xl shadow-lg w-full">
      <h2 className="text-2xl font-bold mb-4 text-gray-800">Golf Scores</h2>
      {loading ? (
        <div className="text-center py-8">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-indigo-600 inline-block"></div>
          <p className="mt-2 text-gray-600">Loading scores...</p>
        </div>
      ) : error ? (
        <div className="text-center py-8 text-red-500 font-medium">{error}</div>
      ) : (
        <>
          <div className="overflow-x-auto">
            <table className="min-w-full divide-y divide-gray-200">
              <thead className="bg-gray-50">
                <tr>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                    Player Name
                  </th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                    Handicap
                  </th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                    Course Name
                  </th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                    Location
                  </th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                    Score
                  </th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                    Date
                  </th>
                </tr>
              </thead>
              <tbody className="bg-white divide-y divide-gray-200">
                {scores.length > 0 ? (
                  scores.map((score) => (
                    <tr
                      key={score.id}
                      className="hover:bg-gray-100 transition-colors duration-200"
                    >
                      <td className="px-6 py-4 whitespace-nowrap text-sm font-medium text-gray-900">
                        {score.playerName}
                      </td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                        {score.playerHandicap}
                      </td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                        {score.courseName}
                      </td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{`${score.courseCity}, ${score.courseState}`}</td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                        {score.score}
                      </td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                        {score.datePlayed}
                      </td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan="6" className="text-center py-8 text-gray-500">
                      No scores found.
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>

          {/* Pagination controls */}
          <div className="flex justify-between items-center mt-4">
            <p className="text-sm text-gray-700">
              Showing{" "}
              <span className="font-medium">{isNaN(start) ? 0 : start}</span> to{" "}
              <span className="font-medium">{isNaN(end) ? 0 : end}</span> of{" "}
              <span className="font-medium">
                {isNaN(totalElements) ? 0 : totalElements}
              </span>{" "}
              results
            </p>
            <div className="flex items-center space-x-2">
              <button
                onClick={handlePreviousPage}
                disabled={Number(pageInfo.page) === 0}
                className="inline-flex items-center px-4 py-2 border border-gray-300 text-sm font-medium rounded-md text-gray-700 bg-white hover:bg-gray-100 disabled:opacity-50 disabled:cursor-not-allowed transition-colors"
              >
                <ChevronLeft className="mr-2" /> Previous
              </button>
              <button
                onClick={handleNextPage}
                disabled={
                  Number(pageInfo.page) >= Number(pageInfo.totalPages) - 1 ||
                  Number(pageInfo.totalPages) <= 1
                }
                className="inline-flex items-center px-4 py-2 border border-gray-300 text-sm font-medium rounded-md text-gray-700 bg-white hover:bg-gray-100 disabled:opacity-50 disabled:cursor-not-allowed transition-colors"
              >
                Next <ChevronRight className="ml-2" />
              </button>
            </div>
          </div>
        </>
      )}
    </div>
  );
};

export default ScoresTable;