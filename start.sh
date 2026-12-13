#!/usr/bin/env bash
cd "$(dirname "$0")"
java -jar backend/game-service/target/game-service-1.0-SNAPSHOT.jar localhost 8081 &
java -jar backend/player-service/target/player-service-1.0-SNAPSHOT.jar localhost 8082 &
java -jar backend/login-service/target/login-service-1.0-SNAPSHOT.jar localhost 8085 &
java -jar backend/matches-service/target/matches-service-1.0-SNAPSHOT.jar localhost 8083 http://localhost:8081 &
java -jar backend/user-service/target/user-service-1.0-SNAPSHOT.jar localhost 8084 http://localhost:8082 http://localhost:8085 &
wait
