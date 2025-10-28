import React from "react";
import AccountCircleIcon from '@mui/icons-material/AccountCircle';
import HomeIcon from '@mui/icons-material/Home';

function Navigate() {
  return (
    <div className="flex justify-between items-center mt-0 bg-yellow-500 p-4">
      <a href="/" className="text-white flex items-center gap-2 hover:underline">
        Home <HomeIcon/> 
      </a>
      <a href="/info" className="text-white rounded-lg px-4 py-2 hover:underline">
        <AccountCircleIcon/>
      </a>
    </div>
  );
}

export default Navigate;
