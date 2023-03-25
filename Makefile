.PHONY: up
up:
	docker compose up -d

.PHONY: down
down:
	docker compose down

.PHONY: images
images:
	docker compose build

.PHONY: sh
sh:
	docker compose exec dev sh
