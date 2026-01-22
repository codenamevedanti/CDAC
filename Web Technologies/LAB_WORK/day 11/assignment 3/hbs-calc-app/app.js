const express = require('express');
const app = express();
const port = 3000;

// Set view engine to hbs
app.set('view engine', 'hbs');

// Route to render calculator
app.get('/', (req, res) => {
  const num1 = parseFloat(req.query.num1);
  const num2 = parseFloat(req.query.num2);
  let result;

  if (!isNaN(num1) && !isNaN(num2)) {
    result = num1 + num2; // You can change this to any operation
  }

  res.render('calc', { result });
});

app.listen(port, () => {
  console.log(`Server running at http://localhost:${port}`);
});
