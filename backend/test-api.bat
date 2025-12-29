@echo off
echo === Testing Vending Machine API ===

echo.
echo 1. Testing session validation...
curl -s -X GET "http://localhost:8080/api/v1/temp-user/validate/bafeec9bed4c41bdb72bb362335fc0dd"
echo.

echo.
echo 2. Testing machine public endpoint (no session)...
curl -s -X GET "http://localhost:8080/api/v1/machines/public/VM001"
echo.

echo.
echo 3. Testing machine with session...
curl -s -X GET "http://localhost:8080/api/v1/machines/public/VM001/with-session/bafeec9bed4c41bdb72bb362335fc0dd"
echo.

echo.
echo 4. Testing machine with session parameter...
curl -s -X GET "http://localhost:8080/api/v1/machines/public/VM001?sessionId=bafeec9bed4c41bdb72bb362335fc0dd"
echo.

echo.
echo === Test Complete ===
pause
