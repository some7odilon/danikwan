ALTER TABLE region
    ALTER COLUMN code TYPE integer USING code::integer;

ALTER TABLE region
    RENAME COLUMN intitule TO libelle;

ALTER TABLE region
    ADD COLUMN sigle varchar(255) NOT NULL;
