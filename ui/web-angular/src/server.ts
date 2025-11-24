// ui/web-angular/src/server.ts
import { createServer } from 'node:http';
import bootstrap from './main.server';

createServer(async (req, res) => {
  try {
    // Pass a BootstrapContext-like object to match the signature in main.server.ts
    const html = await bootstrap({
      document: '<!DOCTYPE html>',
      server: {
        req,
        res
      }
    } as any);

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

