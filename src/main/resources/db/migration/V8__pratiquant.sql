ALTER TABLE pratiquant
    ADD COLUMN code varchar(100) NOT NULL UNIQUE,
    ADD COLUMN nom varchar(100) NOT NULL,
    ADD COLUMN prenom varchar(100) NOT NULL,
    ADD COLUMN "lieuNaissance" varchar(255),
    ADD COLUMN "dateNaissance" date NOT NULL,
    ADD COLUMN telephone varchar(30) NOT NULL,
    ADD COLUMN sexe varchar(20) NOT NULL,
    ADD COLUMN maturite varchar(20) NOT NULL,
    ADD COLUMN statut varchar(20) NOT NULL,
    ADD COLUMN "avecHandicap" boolean NOT NULL DEFAULT false,
    ADD COLUMN observations varchar(1000),
    ADD COLUMN abandon boolean NOT NULL DEFAULT false,
    ADD COLUMN "dateAbandon" date,
    ADD COLUMN exclu boolean NOT NULL DEFAULT false,
    ADD COLUMN club_id uuid NOT NULL REFERENCES club(id);

CREATE INDEX idx_pratiquant_club ON pratiquant(club_id);
CREATE INDEX idx_pratiquant_code ON pratiquant(code);
CREATE INDEX idx_pratiquant_abandon ON pratiquant(abandon);
CREATE INDEX idx_pratiquant_exclu ON pratiquant(exclu);
