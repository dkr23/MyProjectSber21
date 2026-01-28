SELECT p.name, pizza_name, price, ROUND(price * (1 - discount / 100), 0) AS discount_price, p2.name AS pizzeria_name
FROM person_discounts
INNER JOIN person_order po on person_discounts.person_id = po.person_id
INNER JOIN person p on p.id = person_discounts.person_id
INNER JOIN menu m on person_discounts.pizzeria_id = m.pizzeria_id AND po.menu_id = m.id
INNER JOIN pizzeria p2 on p2.id = person_discounts.pizzeria_id
ORDER BY 1, 2;