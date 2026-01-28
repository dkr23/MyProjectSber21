CREATE MATERIALIZED VIEW mv_dmitriy_visits_and_eats AS
(SELECT pz.name FROM pizzeria AS pz
INNER JOIN person_visits pv on pz.id = pv.pizzeria_id
INNER JOIN menu m on pz.id = m.pizzeria_id
INNER JOIN person p on p.id = pv.person_id
WHERE p.name = 'Dmitriy' AND m.price < 800 AND pv.visit_date = '2022-01-08');

SELECT * FROM mv_dmitriy_visits_and_eats;