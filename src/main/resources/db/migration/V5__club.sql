CREATE TABLE club (
    id                    uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    denomination          varchar(100) NOT NULL UNIQUE,
    sigle                 varchar(100) UNIQUE,
    lieu                  varchar(255) NOT NULL,
    date_ouverture        date,
    code_ms               varchar(100),
    nom_complet_ms        varchar(255),
    grade_ms              varchar(100),
    telephone_ms          varchar(30) NOT NULL,
    email_ms              varchar(255),
    nom_complet_president varchar(255) NOT NULL,
    telephone_president   varchar(30),
    email_president       varchar(255),
    created_at            timestamptz NOT NULL DEFAULT now(),
    updated_at            timestamptz NOT NULL DEFAULT now()
);

