import React from "react";
import SearchIcon from '@mui/icons-material/Search';

function SearchNav() {
  return (
    <form className="flex justify-center mt-4">
      <input
        type="text"
        placeholder="Search..."
        className="border border-gray-300 rounded-l-lg px-4 py-2 w-1/2 focus:outline-none"
      />
      <button className="bg-yellow-500 text-white rounded-r-lg px-4 py-2">
        <SearchIcon />
      </button>
    </form>
  );
}

export default SearchNav;