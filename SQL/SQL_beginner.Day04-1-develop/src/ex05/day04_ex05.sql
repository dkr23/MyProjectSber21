CREATE VIEW v_price_with_discount AS
(SELECT name, pizza_name, price, ROUND(price - price * 0.1) AS discount_price FROM person
    INNER JOIN person_order po on person.id = po.person_id
    INNER JOIN menu m on m.id = po.menu_id
ORDER BY 1,2);

SELECT * FROM v_price_with_discount;