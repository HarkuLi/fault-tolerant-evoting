CREATE TABLE election (
  id BIGINT UNSIGNED AUTO_INCREMENT NOT NULL,
  name VARCHAR(255) NOT NULL,
  end_at timestamp NOT NULL,
  created_at timestamp NULL,
  updated_at timestamp NULL,
  CONSTRAINT pk_election PRIMARY KEY (id)
);

CREATE TABLE choice (
  id BIGINT UNSIGNED AUTO_INCREMENT NOT NULL,
  election_id BIGINT UNSIGNED NOT NULL,
  name VARCHAR(255) NOT NULL,
  created_at timestamp NULL,
  updated_at timestamp NULL,
  CONSTRAINT pk_choice PRIMARY KEY (id)
);

CREATE TABLE `group` (
  id BIGINT UNSIGNED AUTO_INCREMENT NOT NULL,
  election_id BIGINT UNSIGNED NOT NULL,
  name VARCHAR(255) NOT NULL,
  created_at timestamp NULL,
  updated_at timestamp NULL,
  CONSTRAINT pk_group PRIMARY KEY (id)
);

CREATE TABLE vote (
  id BIGINT UNSIGNED AUTO_INCREMENT NOT NULL,
  voter_id BIGINT UNSIGNED NOT NULL,
  choice_id BIGINT UNSIGNED NOT NULL,
  created_at timestamp NULL,
  updated_at timestamp NULL,
  CONSTRAINT pk_vote PRIMARY KEY (id)
);

ALTER TABLE election ADD CONSTRAINT uc_election_name UNIQUE (name);

ALTER TABLE choice ADD CONSTRAINT FK_CHOICE_ON_ELECTION FOREIGN KEY (election_id) REFERENCES election (id);

ALTER TABLE `group` ADD CONSTRAINT FK_GROUP_ON_ELECTION FOREIGN KEY (election_id) REFERENCES election (id);

ALTER TABLE vote ADD CONSTRAINT FK_VOTE_ON_CHOICE FOREIGN KEY (choice_id) REFERENCES choice (id);
