INSERT INTO privilege (code, libelle) VALUES
    ('PRATIQUANT_LIRE',       'Consulter les pratiquants'),
    ('PRATIQUANT_CREER',      'Inscrire un pratiquant'),
    ('PRATIQUANT_MODIFIER',   'Modifier un pratiquant'),
    ('PRATIQUANT_TRANSFERER', 'Transférer un pratiquant'),
    ('PRATIQUANT_ABANDONNER', 'Signaler l abandon d un pratiquant'),
    ('PRATIQUANT_EXCLURE',    'Exclure un pratiquant')
ON CONFLICT (code) DO NOTHING;

INSERT INTO profil_privilege (profil_id, privilege_id)
SELECT p.id, pr.id
FROM profil p
CROSS JOIN privilege pr
WHERE p.code = 'ROOT'
  AND pr.code IN (
      'PRATIQUANT_LIRE',
      'PRATIQUANT_CREER',
      'PRATIQUANT_MODIFIER',
      'PRATIQUANT_TRANSFERER',
      'PRATIQUANT_ABANDONNER',
      'PRATIQUANT_EXCLURE'
  )
ON CONFLICT (profil_id, privilege_id) DO NOTHING;
