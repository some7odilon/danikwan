ALTER TABLE club
    ADD COLUMN "enExercice" boolean NOT NULL DEFAULT true,
    ADD COLUMN suspendu boolean NOT NULL DEFAULT false,
    ADD COLUMN "dateRetrait" date;

CREATE TABLE club_suspension (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    club_id uuid NOT NULL REFERENCES club(id),
    motif varchar(1000) NOT NULL,
    "dateDebut" date NOT NULL,
    "dateFin" date NOT NULL,
    levee boolean NOT NULL DEFAULT false,
    "dateLevee" date,
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now()
);

CREATE INDEX idx_club_suspension_club ON club_suspension(club_id);
CREATE INDEX idx_club_suspension_active ON club_suspension(club_id, levee);
