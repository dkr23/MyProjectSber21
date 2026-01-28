SELECT DISTINCT name FROM person INNER JOIN person_order po on person.id = po.person_id
ORDER BY name;