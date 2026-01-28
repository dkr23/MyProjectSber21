SELECT pizza_name ,pz.name AS pizzeria_name , price FROM menu
JOIN pizzeria pz on pz.id = menu.pizzeria_id WHERE menu.pizza_name LIKE '%mushroom pizza%' OR menu.pizza_name LIKE '%pepperoni pizza%'
ORDER BY 1,2,3;