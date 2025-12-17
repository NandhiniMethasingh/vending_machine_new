-- Sample routes
INSERT IGNORE INTO route_definition_entity (route_id, path_pattern, target_uri, strip_prefix_count, enabled) VALUES
('google-route', '/google/**', 'https://www.google.com', 1, true),
('json-route', '/json/**', 'https://jsonplaceholder.typicode.com', 1, true),
('backend-route', '/api/v1/**', 'http://localhost:8080', 0, true);
