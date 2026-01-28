SELECT m.pizza_name, m.price,pz.name AS pizzeria_name, pv.visit_date FROM menu m
INNER JOIN pizzeria pz on pz.id = m.pizzeria_id
INNER JOIN person_visits pv on pv.pizzeria_id = m.pizzeria_id
INNER JOIN person p on p.id = pv.person_id
WHERE p.name = 'Kate' AND m.price BETWEEN 800 AND 1000
ORDER BY 1,2,3,4;