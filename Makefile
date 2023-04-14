COMPOSE_SERVER := docker compose -f docker-compose.server.yml
COMPOSE_CLIENT := docker compose -f docker-compose.client.yml

.PHONY: prod.server.image
prod.server.image:
	${COMPOSE_SERVER} build

.PHONY: prod.server.up
prod.server.up:
	${COMPOSE_SERVER} up -d

.PHONY: prod.server.down
prod.server.down:
	${COMPOSE_SERVER} down

.PHONY: prod.admin.run
prod.admin.run: prod.server.up
	${COMPOSE_SERVER} exec server evoting-admin

.PHONY: prod.client.image
prod.client.image:
	${COMPOSE_CLIENT} build

.PHONY: prod.client.run
prod.client.run:
	${COMPOSE_CLIENT} run --rm client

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
	docker compose exec dev java -jar ./server/build/libs/server.jar

.PHONY: admin.build
admin.build:
	docker compose exec dev ./gradlew --info :admin:build

.PHONY: admin.run
admin.run: admin.build
	docker compose exec dev java -jar ./admin/build/libs/admin.jar

.PHONY: client.build
client.build:
	docker compose exec dev ./gradlew --info :client:build

.PHONY: client.run
client.run: client.build
	docker compose exec dev java -jar ./client/build/libs/client.jar

.PHONY: sh
sh:
	docker compose exec dev sh

.env: .env.example
	cp $< $@
