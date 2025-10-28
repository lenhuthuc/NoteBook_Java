import { useState } from 'react'
import SearchNav from './SearchNav'
import Footer from './Footer'
import './App.css'
import './Note'
import Note from './Note'
import Navigate from './Navigate'

function App() {
  const notes = {
    title: "Sample Note",
    content: "This is a sample note content.",
    date: "2023-10-01"
  }
  return (
    <div>
      <Navigate />
      <SearchNav />
      <center className='text-yellow-500 text-7xl mt-4'>Note</center>
      <Note note = {notes}/>
      <Footer/>
    </div>
  )
}

export default App
