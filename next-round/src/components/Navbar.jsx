export default function Navbar() {

  return (

    <div className="bg-gradient-to-r from-black to-gray-800 text-white px-8 py-4 flex justify-between items-center">

      <h1 className="text-2xl font-bold">
        NextRound
      </h1>

      <div className="space-x-4">

        <button
          onClick={() => {
            window.location.href = "/dashboard";
          }}
          className="hover:text-gray-300"
        >
          Dashboard
        </button>

        <button
          onClick={() => {
            window.location.href = "/interview";
          }}
          className="hover:text-gray-300"
        >
          Interview
        </button>

        <button
          onClick={() => {

            localStorage.removeItem("token");

            window.location.href = "/";
          }}
          className="bg-red-500 px-4 py-2 rounded-lg"
        >
          Logout
        </button>

      </div>

    </div>
  );
}