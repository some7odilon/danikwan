CREATE TABLE region (
    id          uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    code        varchar(100) NOT NULL UNIQUE,
    intitule    varchar(100) NOT NULL,
    created_at  timestamptz NOT NULL DEFAULT now(),
    updated_at  timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE pratiquant (
    id          uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    created_at  timestamptz NOT NULL DEFAULT now(),
    updated_at  timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE section (
    id             uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    intitule       varchar(100) NOT NULL UNIQUE,
    date_creation  date NOT NULL,
    responsable_id uuid NOT NULL REFERENCES pratiquant(id),
    region_id      uuid NOT NULL REFERENCES region(id),
    en_exercice    boolean NOT NULL DEFAULT true,
    created_at     timestamptz NOT NULL DEFAULT now(),
    updated_at     timestamptz NOT NULL DEFAULT now()
);

CREATE INDEX idx_section_responsable ON section(responsable_id);
CREATE INDEX idx_section_region ON section(region_id);
CREATE INDEX idx_section_en_exercice ON section(en_exercice);
