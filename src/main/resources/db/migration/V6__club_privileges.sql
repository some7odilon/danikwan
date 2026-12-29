INSERT INTO privilege (code, libelle) VALUES
    ('CLUB_LIRE',      'Consulter les clubs'),
    ('CLUB_CREER',     'Créer un club'),
    ('CLUB_MODIFIER',  'Modifier un club'),
    ('CLUB_SUPPRIMER', 'Supprimer un club')
ON CONFLICT (code) DO NOTHING;

INSERT INTO profil_privilege (profil_id, privilege_id)
SELECT p.id, pr.id
FROM profil p
CROSS JOIN privilege pr
WHERE p.code = 'ROOT'
  AND pr.code IN ('CLUB_LIRE', 'CLUB_CREER', 'CLUB_MODIFIER', 'CLUB_SUPPRIMER')
ON CONFLICT (profil_id, privilege_id) DO NOTHING;
