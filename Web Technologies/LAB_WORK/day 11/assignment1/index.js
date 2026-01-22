const express = require('express');
const users = require('./MOCK_DATA.json');
const f= require('fs')
const port = 3000;
let app = express();


app.get('/', (req, res) => {
    res.send("Hello");
});

app.get('/users', (req, res) => {
    res.json(users);
});
app.use(express.urlencoded({
    extended: false
}));
app.use(express.json());

app.post('/adduser', (req, res) => {
    const data = req.body;
    console.log("data" + data.email);
    users.push({ data, id: users.length + 1 });

    f.writefile('/MOCK_DATA.json', JSON.stringify(users), (err) => { console.log(err); });

    return res.json("Data Added");
});

app.listen(port, () => {
    console.log('Server is running');
});
