INSERT INTO subjects (class_id, stream_id, name)
SELECT c.id, st.id, v.name
FROM academic_classes c
JOIN boards b ON b.id = c.board_id
JOIN streams st ON st.code = 'SCIENCE'
CROSS JOIN (
    VALUES
        ('English'),
        ('Physics'),
        ('Chemistry'),
        ('Mathematics & Statistics'),
        ('Biology')
) AS v(name)
WHERE b.code = 'MSBSHSE'
  AND c.class_number IN (11, 12);
