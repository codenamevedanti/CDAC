const h = require('http');
var url = require('url');

const server = h.createServer(
    function (request, response) {
        let d = request.url;
        let d1 = url.parse(d, true).query;
        response.writeHead(300, { 'content-type': 'text/JSON' });
        console.log(request.headers);
        if (d1.name == 'VMD') {
            response.write("<h1>" + d1.name + "</h1>");
        }
        else
            response.write(JSON.stringify({
                message: "Namaskar!! "
            }));

        response.end();
    }
);

server.listen(8080);
