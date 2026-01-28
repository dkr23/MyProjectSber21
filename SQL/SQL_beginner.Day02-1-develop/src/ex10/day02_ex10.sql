WITH person_name1 AS (
    SELECT p1.name, p1.address, p1.id 
    FROM person p1
),
person_name2 AS (
    SELECT p2.name, p2.address, p2.id 
    FROM person p2
)
SELECT person_name1.name AS person_name1, person_name2.name AS person_name2, person_name1.address AS common_address 
FROM person_name1 
JOIN person_name2 ON person_name1.address = person_name2.address
WHERE person_name1.id > person_name2.id
ORDER BY 1, 2, 3;