import { useState, useEffect } from "react";
import axios from "axios";
import Navbar from "../components/Navbar";

export default function Interview() {

  const [questions, setQuestions] = useState([]);

  const [currentQuestion, setCurrentQuestion] = useState(null);

  const [currentIndex, setCurrentIndex] = useState(0);

  const [answer, setAnswer] = useState("");

  const [result, setResult] = useState(null);

  const [loading, setLoading] = useState(true);

  const token = localStorage.getItem("token");

  useEffect(() => {

    startInterview();

  }, []);

  const startInterview = async () => {

    try {

      setLoading(true);

      const response = await axios.post(
        `${import.meta.env.VITE_API_BASE_URL}/api/interview/start`,
        {
          category: "Spring Security",
          difficulty: "MEDIUM",
        },
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setQuestions(response.data);

      if (response.data.length > 0) {

        setCurrentQuestion(response.data[0]);
      }

      setLoading(false);

    } catch (error) {

      console.error(error);

      alert("Failed to load questions");

      setLoading(false);
    }
  };

  const handleSubmit = async (e) => {

    e.preventDefault();

    try {

      const response = await axios.post(
        `${import.meta.env.VITE_API_BASE_URL}/api/interview/answer`,
        {
          questionId: currentQuestion.id,
          userAnswer: answer,
        },
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setResult(response.data);

    } catch (error) {

      console.error(error);

      alert("Failed to submit answer");
    }
  };

  const handleNextQuestion = () => {

    const nextIndex = currentIndex + 1;

    if (nextIndex < questions.length) {

      setCurrentIndex(nextIndex);

      setCurrentQuestion(
        questions[nextIndex]
      );

      setAnswer("");

      setResult(null);

    } else {

      window.location.href = "/summary";
    }
  };

  if (loading) {

    return (

      <>
        <Navbar />

        <div className="min-h-screen flex items-center justify-center">

          <h1 className="text-3xl font-bold">
            Loading Interview...
          </h1>

        </div>
      </>
    );
  }

  return (
    <>
      <Navbar />

      <div className="min-h-screen bg-gradient-to-br from-gray-100 to-gray-300 p-8">

        <div className="max-w-3xl mx-auto bg-white p-8 rounded-2xl shadow-lg">

          <h1 className="text-4xl font-bold mb-6">
            AI Interview Round
          </h1>

          <p className="text-gray-600 mb-4">
            Question {currentIndex + 1} of {questions.length}
          </p>

          <div className="mb-6">

            <h2 className="text-2xl font-semibold mb-4">
              Question
            </h2>

            <div className="bg-gray-100 p-4 rounded-lg">

              {currentQuestion?.description}

            </div>

          </div>

          <form onSubmit={handleSubmit}>

            <textarea
              rows="8"
              placeholder="Write your answer..."
              className="w-full border rounded-lg p-4"
              value={answer}
              onChange={(e) =>
                setAnswer(e.target.value)
              }
            />

            <button
              type="submit"
              className="mt-4 bg-black text-white px-6 py-3 rounded-lg hover:bg-gray-800"
            >
              Submit Answer
            </button>

          </form>

          {result && (

            <div className="mt-8 border-t pt-6">

              <h2 className="text-2xl font-bold mb-4">
                AI Evaluation
              </h2>

              <div className="bg-gray-100 p-6 rounded-lg">

                <p className="text-xl font-semibold mb-3">
                  Score: {result.score}
                </p>

                <p className="whitespace-pre-wrap">
                  {result.feedback}
                </p>

              </div>

              <button
                onClick={handleNextQuestion}
                className="mt-6 bg-blue-600 text-white px-6 py-3 rounded-lg hover:bg-blue-700"
              >
                Next Question
              </button>

            </div>
          )}

        </div>

      </div>
    </>
  );
}