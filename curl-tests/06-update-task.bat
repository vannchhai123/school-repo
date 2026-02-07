@echo off
echo Update task
curl -X PUT http://localhost:8000/api/tasks/1 ^
  -H "Content-Type: application/json" ^
  -d @update-task.json
pause
