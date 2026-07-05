# i2i-Redis Assignment

## About this project
This project runs Redis and RedisInsight in Docker, then uses a small Java program
to connect to Redis, insert 10,000 dummy `Person` objects, and read them all back.
Each Person is stored as a JSON string, and a few results are printed to the console
to confirm the insert/retrieve cycle works. RedisInsight is used to visually verify
that all 10,000 keys exist in the database.

## Tech used
- Redis (`redis:latest`) in Docker, port 6379
- RedisInsight (`redis/redisinsight:latest`) in Docker, port 5540
- Java + Maven
- Jedis (Redis client) + Gson (JSON serialization)

## How the data is stored
Each Person is converted to a JSON string with Gson and stored under a key.
- Key: `person:1`, `person:2`, ... `person:10000`
- Value: `{"id":1,"name":"Person1","age":21}`

## Setup

### 1. Start Redis + RedisInsight
The easiest way is with the included `docker-compose.yml`, which starts both at once:
```bash
docker compose up -d
```

Or start them manually with two commands:
```bash
docker run -d --name my-redis -p 6379:6379 redis:latest
docker run -d --name my-redisinsight -p 5540:5540 redis/redisinsight:latest
```

### 2. Connect RedisInsight to Redis
Open http://localhost:5540 and add a database using:
`redis://host.docker.internal:6379`

RedisInsight runs in a container, so it reaches Redis via `host.docker.internal`,
not `localhost`. (If both were started with docker compose, you can also use the
service name `redis` as the host.)

### 3. Run the Java program
```bash
mvn compile exec:java
```
