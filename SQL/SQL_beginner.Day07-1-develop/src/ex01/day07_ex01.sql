SELECT p.name, COUNT(*) as visits_count
FROM person_visits as pv
INNER JOIN person p on pv.person_id = p.id
GROUP BY p.name 
ORDER BY visits_count DESC, p.name ASC LIMIT 4;