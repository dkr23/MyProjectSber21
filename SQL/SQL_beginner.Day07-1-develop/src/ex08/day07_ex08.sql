SELECT address, p.name, COUNT(po.person_id) AS count_of_orders FROM person INNER JOIN person_order po on person.id = po.person_id
INNER JOIN menu m on m.id = po.menu_id INNER JOIN pizzeria p on p.id = m.pizzeria_id
group by address, p.name
ORDER BY 1, 2;