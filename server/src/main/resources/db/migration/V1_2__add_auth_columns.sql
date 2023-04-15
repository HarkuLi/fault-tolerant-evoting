ALTER TABLE voter ADD challenge TINYBLOB NULL;

ALTER TABLE voter ADD auth_token VARCHAR(255) NULL;

ALTER TABLE voter ADD authed_at timestamp NULL;

ALTER TABLE voter ADD CONSTRAINT uc_voter_auth_token UNIQUE (auth_token);
