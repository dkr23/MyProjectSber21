SELECT pizza_name,price,pz.name AS pizzeria_name FROM menu 
LEFT JOIN (SELECT menu_id FROM person_order po) AS lj on menu.id = lj.menu_id
INNER JOIN pizzeria pz on pz.id = menu.pizzeria_id 
WHERE lj.menu_id IS NULL
ORDER BY 2,3;