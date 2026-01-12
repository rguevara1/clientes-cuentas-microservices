
#!/bin/bash
mvn -q -f cliente-service/pom.xml clean package -DskipTests
mvn -q -f cuenta-service/pom.xml clean package -DskipTests
docker-compose down
docker-compose build
docker-compose up -d
