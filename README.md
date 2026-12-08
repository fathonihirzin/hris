# HRIS API

Spring Boot 4.2.0 · Java 17 · JPA · PostgreSQL · Lombok

## Requirements

- Docker with Compose v2

## Quick start (Linux Only)
```bash
git clone https://github.com/fathonihirzin/hris.git
cd hris
cp .env.example .env
docker compose up --build -d
```

## Running project in intelleij

```bash
1. set SDK 17 in Project Structure
2. makesure maven home path set to Bundled
3. setup database (see .env.example for reference)
```
![img.png](img.png)

API is live at http://localhost:8080

