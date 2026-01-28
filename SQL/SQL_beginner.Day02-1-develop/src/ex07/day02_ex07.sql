SELECT pz.name FROM pizzeria pz
INNER JOIN person_visits pv on pz.id = pv.pizzeria_id
INNER JOIN menu m on pz.id = m.pizzeria_id
INNER JOIN person p on p.id = pv.person_id
WHERE (p.name ='Dmitriy' AND m.price < 800 AND pv.visit_date = '2022-01-08');