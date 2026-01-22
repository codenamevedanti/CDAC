const http = require("http");
const server = http.createServer((req, res) => {
    res.writeHead(200, { 'content-Type': 'text/html' });
    res.end('Hello,You are on Mars!!! \n')
});
server.listen(8081);