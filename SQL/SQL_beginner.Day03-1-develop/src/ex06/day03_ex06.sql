WITH
    piz1 AS (SELECT pizza_name , pz.name AS pizzeria_name , price FROM menu m INNER JOIN pizzeria pz on pz.id = m.pizzeria_id),
	
    piz2 AS (SELECT  pizza_name , pz2.name AS pizzeria_name, price FROM menu m  INNER JOIN pizzeria pz2 on pz2.id = m.pizzeria_id)
SELECT piz1.pizza_name , piz1.pizzeria_name AS pizzeria_name_1, piz2.pizzeria_name AS pizzeria_name_2, piz1.price FROM piz1 INNER JOIN piz2 on piz1.pizza_name = piz2.pizza_name
WHERE piz1.price = piz2.price AND piz1.pizzeria_name< piz2.pizzeria_name
ORDER BY 1;