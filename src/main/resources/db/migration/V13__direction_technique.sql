CREATE TABLE direction_technique (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    territoire varchar(20) NOT NULL,
    section_id uuid REFERENCES section(id),
    dt varchar(255) NOT NULL,
    dta varchar(255) NOT NULL,
    date_debut_exercice date,
    date_fin_exercice date,
    en_exercice boolean NOT NULL DEFAULT true,
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now(),
    CONSTRAINT ck_dt_nationale_sans_section
        CHECK (territoire <> 'NATIONALE' OR section_id IS NULL),
    CONSTRAINT ck_dt_territoriale_avec_section
        CHECK (territoire = 'NATIONALE' OR section_id IS NOT NULL)
);

CREATE INDEX idx_direction_technique_section ON direction_technique(section_id);
