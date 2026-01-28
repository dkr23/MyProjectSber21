SELECT pizzeria.name , count(pizzeria_id) AS count_of_orders, ROUND(AVG(price),2) AS average_price, MAX(price) AS max_price, MIN(price) AS min_price FROM pizzeria
INNER JOIN menu m on pizzeria.id = m.pizzeria_id
INNER JOIN person_order po on m.id = po.menu_id
group by pizzeria.name
ORDER BY 1;