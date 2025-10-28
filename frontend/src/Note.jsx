import React, { useRef } from 'react';
import Draggable from 'react-draggable'; 

function Note({ note }) {
  const nodeRef = useRef(null); 

  return (
    <Draggable nodeRef={nodeRef}>
      <div
        ref={nodeRef} 
        className="bg-white shadow-md rounded-lg border border-gray-300 w-full max-w-xs overflow-hidden cursor-pointer"
      >
        <div className="bg-yellow-400 px-4 py-4">
          <h2 className="text-xl font-semibold text-white">{note.title}</h2>
        </div>
        <div className="p-4">
          <p className="text-gray-700 mb-2">{note.content}</p>
          <p className="text-gray-500 text-sm">{note.date}</p>
        </div>
      </div>
    </Draggable>
  );
}

export default Note;
