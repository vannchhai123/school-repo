@echo off
echo Update task
curl -X PUT http://localhost:8000/v2/api/products/1 ^
  -H "Content-Type: application/json" ^
  -d @update-task.json
pause
