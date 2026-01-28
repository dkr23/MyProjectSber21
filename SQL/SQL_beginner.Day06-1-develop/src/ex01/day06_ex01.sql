insert into person_discounts(id, person_id, pizzeria_id, discount)
Select ROW_NUMBER() OVER () AS id,
	person_id, pizzeria_id,
	CASE
		WHEN COUNT(*) = 1 THEN 10.5
		WHEN COUNT(*) = 2 THEN 22
		ELSE 30
	END AS discounts
	FROM person_order INNER JOIN menu m on m.id = person_order.menu_id
       GROUP BY person_id, pizzeria_id
        ORDER BY 2;
SELECT * FROM person_discounts;