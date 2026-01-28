WITH names1 AS(SELECT name FROM person INNER JOIN person_order po on person.id = po.person_id
                           INNER JOIN menu m on m.id = po.menu_id WHERE m.pizza_name = 'pepperoni pizza' AND person.gender = 'female'),
    names2 AS(SELECT name FROM person INNER JOIN person_order po on person.id = po.person_id
                           INNER JOIN menu m on m.id = po.menu_id WHERE m.pizza_name = 'cheese pizza' AND person.gender = 'female')
SELECT names1.name FROM names1
INTERSECT
SELECT names2.name FROM names2;