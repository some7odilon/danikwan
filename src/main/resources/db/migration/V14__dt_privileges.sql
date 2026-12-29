INSERT INTO privilege (code, libelle) VALUES
    ('DT_LIRE', 'Consulter les directions techniques'),
    ('DT_CREER', 'Créer une direction technique'),
    ('DT_MODIFIER', 'Modifier une direction technique')
ON CONFLICT (code) DO NOTHING;

INSERT INTO profil_privilege (profil_id, privilege_id)
SELECT p.id, pr.id
FROM profil p
CROSS JOIN privilege pr
WHERE p.code = 'ROOT'
  AND pr.code IN ('DT_LIRE', 'DT_CREER', 'DT_MODIFIER')
ON CONFLICT (profil_id, privilege_id) DO NOTHING;
