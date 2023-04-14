CREATE TABLE voter (
  id BIGINT UNSIGNED AUTO_INCREMENT NOT NULL,
  name VARCHAR(255) NOT NULL,
  `group` VARCHAR(255) NOT NULL,
  public_key VARCHAR(127) NOT NULL,
  created_at timestamp NULL,
  updated_at timestamp NULL,
  CONSTRAINT pk_voter PRIMARY KEY (id)
);

ALTER TABLE voter ADD CONSTRAINT uc_voter_name UNIQUE (name);
