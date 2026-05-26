import { useEffect, useState } from "react";
import axios from "axios";
import Navbar from "../components/Navbar";

export default function Dashboard() {

  const [stats, setStats] = useState(null);

  const [leaderboard, setLeaderboard] = useState([]);

  const [recent, setRecent] = useState([]);

  const token = localStorage.getItem("token");

  useEffect(() => {

    fetchDashboardData();

  }, []);

  const fetchDashboardData = async () => {

    try {

      const headers = {
        Authorization: `Bearer ${token}`,
      };

      const statsResponse = await axios.get(
        `${import.meta.env.VITE_API_BASE_URL}/api/interview/performance/summary`,
        { headers }
      );

      const leaderboardResponse = await axios.get(
        `${import.meta.env.VITE_API_BASE_URL}/api/interview/leaderboard`,
        { headers }
      );

      const recentResponse = await axios.get(
        `${import.meta.env.VITE_API_BASE_URL}/api/interview/recent`,
        { headers }
      );

      setStats(statsResponse.data);

      setLeaderboard(leaderboardResponse.data);

      setRecent(recentResponse.data);

    } catch (error) {

      console.error(error);

      alert("Failed to load dashboard");
    }
  };

  return (
     <>
     <Navbar/>

    <div className="min-h-screen bg-gradient-to-br from-gray-100 to-gray-300 p-8">

      <h1 className="text-4xl font-bold mb-8">
        NextRound Dashboard
      </h1>
      <button
  onClick={() => {
    localStorage.removeItem("token");
    window.location.href = "/";
  }}
  className="bg-red-500 text-white px-4 py-2 rounded-lg mb-6"
>
  Logout
</button>
<button
  onClick={() => {
    window.location.href = "/interview";
  }}
  className="bg-black text-white px-4 py-2 rounded-lg mb-8 ml-4"
>
  Start Interview
</button>

      {stats && (

        <div className="grid grid-cols-1 md:grid-cols-4 gap-4 mb-10">

          <div className="bg-white p-6 rounded-2xl shadow-lg hover:shadow-2xl transition duration-300">
            <h2 className="text-lg font-semibold">
              Total Answers
            </h2>

            <p className="text-3xl font-bold mt-2">
              {stats.totalAnswers}
            </p>
          </div>

          <div className="bg-white p-6 rounded-2xl shadow-lg hover:shadow-2xl transition duration-300">
            <h2 className="text-lg font-semibold">
              Average Score
            </h2>

            <p className="text-3xl font-bold mt-2">
              {stats.averageScore}
            </p>
          </div>

          <div className="bg-white p-6 rounded-2xl shadow-lg hover:shadow-2xl transition duration-300">
            <h2 className="text-lg font-semibold">
              Highest Score
            </h2>

            <p className="text-3xl font-bold mt-2">
              {stats.highestScore}
            </p>
          </div>

          <div className="bg-white p-6 rounded-2xl shadow-lg hover:shadow-2xl transition duration-300">
            <h2 className="text-lg font-semibold">
              Lowest Score
            </h2>

            <p className="text-3xl font-bold mt-2">
              {stats.lowestScore}
            </p>
          </div>

        </div>
      )}

      <div className="grid grid-cols-1 md:grid-cols-2 gap-8">

        <div className="bg-white p-6 rounded-2xl shadow-lg hover:shadow-2xl transition duration-300">

          <h2 className="text-2xl font-bold mb-4">
            Leaderboard
          </h2>

          <div className="space-y-4">

            {leaderboard.map((item) => (

              <div
                key={item.id}
                className="border p-4 rounded-lg"
              >

                <p className="font-semibold">
                  Score: {item.score}
                </p>

                <p className="text-sm text-gray-600">
                  {item.userAnswer}
                </p>

              </div>
            ))}

          </div>

        </div>

        <div className="bg-white p-6 rounded-2xl shadow-lg hover:shadow-2xl transition duration-300">

          <h2 className="text-2xl font-bold mb-4">
            Recent Activity
          </h2>

          <div className="space-y-4">

            {recent.map((item) => (

              <div
                key={item.id}
                className="border p-4 rounded-lg"
              >

                <p className="font-semibold">
                  Score: {item.score}
                </p>

                <p className="text-sm text-gray-600">
                  {item.userAnswer}
                </p>

              </div>
            ))}

          </div>

        </div>

      </div>

    </div>
    </>
  );
}