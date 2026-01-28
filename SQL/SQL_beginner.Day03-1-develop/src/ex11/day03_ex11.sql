UPDATE menu
SET price = price * 0.9
WHERE pizza_name = 'greek pizza';

SELECT pizza_name, price FROM menu WHERE id = 19;