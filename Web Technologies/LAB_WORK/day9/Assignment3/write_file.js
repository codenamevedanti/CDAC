const f = require('fs');
f.writeFile('new_sample.txt', "This is Web Based Technologies.", (err) => {
    console.log(err);
});
