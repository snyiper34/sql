SELECT
    s.name AS student_name,
    s.age AS student_age,
    f.name AS faculty_name
FROM students s
LEFT JOIN faculties f ON s.faculty_id = f.id
ORDER BY s.id;

SELECT
    s.id,
    s.name AS student_name,
    s.age AS student_age,
    a.file_path,
    a.file_size,
    a.media_type
FROM students s
INNER JOIN avatars a ON s.id = a.student_id
ORDER BY s.id;


SELECT
    s.id,
    s.name AS student_name,
    s.age AS student_age
FROM students s
WHERE EXISTS (SELECT 1 FROM avatars a WHERE a.student_id = s.id)
ORDER BY s.id;
