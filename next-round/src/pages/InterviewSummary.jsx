import Navbar from "../components/Navbar";

export default function InterviewSummary() {

  return (

    <>
      <Navbar />

      <div className="min-h-screen bg-gradient-to-br from-gray-100 to-gray-300 flex items-center justify-center">

        <div className="bg-white p-10 rounded-2xl shadow-xl text-center max-w-xl">

          <h1 className="text-4xl font-bold mb-6">
            Interview Completed
          </h1>

          <p className="text-lg text-gray-700 mb-8">
            Great job completing your AI interview round.
          </p>

          <button
            onClick={() => {
              window.location.href = "/dashboard";
            }}
            className="bg-black text-white px-6 py-3 rounded-lg hover:bg-gray-800"
          >
            Return to Dashboard
          </button>

        </div>

      </div>
    </>
  );
}