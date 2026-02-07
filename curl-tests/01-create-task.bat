@echo off
curl -X POST http://localhost:8000/api/tasks 
    -H "Content-Type: application/json" 
    -d @create-task.json
pause
