WITH
men AS (SELECT pz.name FROM person p INNER JOIN person_order po on p.id = po.person_id
	   INNER JOIN menu m on m.id = po.menu_id
	   INNER JOIN pizzeria pz on pz.id = m.pizzeria_id
	   WHERE p.gender = 'male'),
women AS (SELECT pz.name FROM person p INNER JOIN person_order po on p.id = po.person_id
	   INNER JOIN menu m on m.id = po.menu_id
	   INNER JOIN pizzeria pz on pz.id = m.pizzeria_id
	   WHERE p.gender = 'female'),
		prefermen AS (SELECT men.name FROM men 
						EXCEPT SELECT women.name FROM women),
		preferwomen AS (SELECT women.name FROM women
						EXCEPT SELECT men.name FROM men)
SELECT prefermen.name FROM prefermen
UNION 
SELECT preferwomen.name FROM preferwomen
ORDER BY 1;