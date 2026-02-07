@echo off
curl -X POST http://localhost:8000/v2/api/products
    -H "Content-Type: application/json" 
    -d @create-product.json
pause
