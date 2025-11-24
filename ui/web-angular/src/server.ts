import 'zone.js/node';
import { createServer } from 'node:http';
import bootstrap from './main.server';

createServer(async (req, res) => {
  try {
    const html = await bootstrap();
    res.writeHead(200, { 'Content-Type': 'text/html' });
    res.end(html);
  } catch (err) {
    console.error(err);
    res.writeHead(500);
    res.end('Server error');
  }
}).listen(4000, () => {
  console.log('Angular SSR server running at http://localhost:4000');
});
