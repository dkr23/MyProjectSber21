WITH
    vis AS (SELECT DISTINCT p.name FROM pizzeria p INNER JOIN person_visits pv on p.id = pv.pizzeria_id
                           INNER JOIN person p2 on p2.id = pv.person_id WHERE p2.name = 'Andrey'),
    ord AS (SELECT DISTINCT p.name FROM pizzeria p INNER JOIN person_visits v on p.id = v.pizzeria_id INNER JOIN person p3 on v.person_id = p3.id
                          INNER JOIN person_order po on po.order_date = v.visit_date WHERE p3.name = 'Andrey')
SELECT vis.name FROM vis
EXCEPT
SELECT ord.name FROM ord;