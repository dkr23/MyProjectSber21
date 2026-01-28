SELECT p.name FROM person p
INNER JOIN person_order po on p.id = po.person_id
INNER JOIN menu m on m.id = po.menu_id
WHERE (p.address = 'Moscow' OR p.address = 'Samara') 
AND ((m.pizza_name ='pepperoni pizza' OR m.pizza_name ='mushroom pizza') AND p.gender = 'male')
ORDER BY 1 DESC;