INSERT INTO privilege (code, libelle) VALUES
    ('SECTION_LIRE',     'Consulter les sections'),
    ('SECTION_CREER',    'Créer une section'),
    ('SECTION_MODIFIER', 'Modifier une section')
ON CONFLICT (code) DO NOTHING;

INSERT INTO profil_privilege (profil_id, privilege_id)
SELECT p.id, pr.id
FROM profil p
CROSS JOIN privilege pr
WHERE p.code = 'ROOT'
  AND pr.code IN ('SECTION_LIRE', 'SECTION_CREER', 'SECTION_MODIFIER')
ON CONFLICT (profil_id, privilege_id) DO NOTHING;

