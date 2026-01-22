const express = require('express');
const app = express();


app.use((req, res, next) => {
  req.customData = {
    user: 'John Doe',
    role: 'admin',
    timestamp: new Date()
  };
  next(); // Pass control to the next middleware or route
});


app.get('/', (req, res) => {
  res.send(`
    <h1>Welcome ${req.customData.user}</h1>
    <p>Role: ${req.customData.role}</p>
    <p>Accessed at: ${req.customData.timestamp}</p>
  `);
});


app.listen(3000, () => {
  console.log('Server is running on http://localhost:3000');
});
