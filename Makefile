.PHONY: up
up:
	docker compose up -d

.PHONY: down
down:
	docker compose down

.PHONY: images
images:
	docker compose build

.PHONY: server.build
server.build:
	docker compose exec dev ./gradlew --info :server:build

.PHONY: server.run
server.run: server.build
	docker compose exec dev java -jar ./server/build/libs/server-0.0.1-SNAPSHOT.jar

.PHONY: client.build
client.build:
	docker compose exec dev ./gradlew --info :client:build

.PHONY: client.run
client.run: client.build
	docker compose exec dev java -jar ./client/build/libs/client-0.0.1-SNAPSHOT.jar

.PHONY: sh
sh:
	docker compose exec dev sh
