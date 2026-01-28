(SELECT order_date AS action_date, p.name AS person_name FROM person_order
    INNER JOIN person p on p.id = person_id)
INTERSECT
(SELECT visit_date, p.name FROM person_visits
    INNER JOIN person p on p.id = person_visits.person_id)
ORDER BY 1 ASC, 2 DESC;