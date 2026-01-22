const express = require('express');
const app = express();
const PORT = 3000;
const users = require('./users.json');
const path = require('path');


app.use(express.json());

app.get('/users', (req, res) => {
  res.json(users);
});

app.get('/users/aboutus', (req, res) => {
  res.sendFile(path.join(__dirname, 'public', 'aboutus.html'));
});

app.get('/users/:id', (req, res) => {
  const user = users.find(u => u.id === parseInt(req.params.id));
  user ? res.json(user) : res.status(404).send('User not found');
});

app.get('/users/:id/:email', (req, res) => {
  const { id, email } = req.params;
  const user = users.find(u => u.id === parseInt(id) && u.email === email);
  user ? res.json(user) : res.status(404).send('User not found');
});

app.put('/users/:id', (req, res) => {
  const userId = parseInt(req.params.id);
  const updatedData = req.body;
  const user = users.find(u => u.id === userId);

  if (!user) {
    return res.status(404).send('User not found');
  }

  Object.assign(user, updatedData);
  res.json(user);
});

app.post('/users', (req, res) => {
  const newUser = req.body;
  if (!newUser.id || !newUser.name || !newUser.email) {
    return res.status(400).send('Missing required user fields');
  }
  const exists = users.some(u => u.id === newUser.id);
  if (exists) {
    return res.status(409).send('User with this ID already exists');
  }
  users.push(newUser);
  res.status(201).json(newUser);
});


// 4. DELETE user by ID
app.delete('/users/:id', (req, res) => {
  const index = users.findIndex(u => u.id === parseInt(req.params.id));
  if (index !== -1) {
    users.splice(index, 1);
    res.send('User deleted');
  } else {
    res.status(404).send('User not found');
  }
});

app.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}`);
});
