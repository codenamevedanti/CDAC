import React from 'react';

function App() {
  const student = {
    name: 'Ravi Kumar',
    age: 21,
    course: 'Computer Science',
    city: 'Pune'
  };

  return (
    <div style={{ padding: '20px', fontFamily: 'Arial' }}>
      <h1>Student Profile</h1>
      <p><strong>Name:</strong> {student.name}</p>
      <p><strong>Age:</strong> {student.age}</p>
      <p><strong>Course:</strong> {student.course}</p>
      <p><strong>City:</strong> {student.city}</p>
    </div>
  );
}

export default App;
