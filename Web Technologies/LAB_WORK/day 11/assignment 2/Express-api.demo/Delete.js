const express = require('express');
const app = express();
app.use(express.json()); // Middleware to parse JSON bodies

// Sample in-memory users array
let users1 = [
    { id: 1, name: 'Alice' },
    { id: 15, name: 'Bob' },
    { id: 3, name: 'Charlie' }
];

// DELETE route to remove a user by ID
app.delete('/users/:id', (req, res) => {
    const id = Number(req.params.id); // Convert ID from string to number
    const userIndex = users1.findIndex(user => user.id === id);

    if (userIndex === -1) {
        return res.status(404).send('Data not found');
    }

    const deletedItem = users1.splice(userIndex, 1); // Remove user from array
    return res.json({ message: 'User deleted', user: deletedItem[0] });
});

// Start the server
const PORT = 3000;
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
});
