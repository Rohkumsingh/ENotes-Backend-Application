# Sample API Requests

## Register
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice","email":"alice@example.com","password":"Pass@123"}'
```

## Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"alice@example.com","password":"Pass@123"}'
```

## Create Note
```bash
curl -X POST http://localhost:8080/api/notes \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -F 'note={"title":"Sprint Plan","content":"Plan content","favorite":false};type=application/json'
```

## List Notes
```bash
curl -X GET "http://localhost:8080/api/notes?page=0&size=10" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## Create Todo
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"title":"Buy groceries","status":"TODO","priority":"MEDIUM"}'
```
```
