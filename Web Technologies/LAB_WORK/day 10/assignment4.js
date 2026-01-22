const express = require('express')
const users = require('./MOCK_DATA.json');
const port = 3000;
const app = express();
app.get('/', (req, res) => {
    res.send("You are on Localhost.");
});

app.get('/users', (req, res) => {
    res.json(users);
});

// app.get('/users/:id', (req, res) => {
//     const id = Number(req.params.id);
//     const user = users.find(
//         user => user.id === id
//     )
//     return res.json(user);
// });
//req param    string 
app.delete('/users/:id', (req, res) => {
    const id = Number(req.params.id);  // 15
    //console.log(id);
    const userIndex = users.findIndex(
        user => user.id === id
    )
    if (userIndex === -1)
        return res.status(404).send('Data not found');

    const deletedItem = users.splice(userIndex, 1);
    return res.json("Dae ");
});

app.listen(port);
console.log("Hello");