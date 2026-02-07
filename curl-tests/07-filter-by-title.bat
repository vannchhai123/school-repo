@echo off
echo Filter tasks by title
    curl "http://localhost:8000/api/tasks?completed=true"
pause
