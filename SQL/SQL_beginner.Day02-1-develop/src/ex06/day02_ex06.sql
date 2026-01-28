SELECT pizza_name,pz.name AS pizzeria_name FROM menu m
INNER JOIN person_order po on po.menu_id = m.id
INNER JOIN pizzeria pz on pz.id = m.pizzeria_id
INNER JOIN person p on p.id = po.person_id WHERE p.name ='Denis' OR p.name = 'Anna'
ORDER BY 1,2;