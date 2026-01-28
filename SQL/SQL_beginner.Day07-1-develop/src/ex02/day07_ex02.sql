WITH top_visits AS (SELECT name, count(name), 'visit' AS action_type
    FROM pizzeria INNER JOIN person_visits pv on pizzeria.id = pv.pizzeria_id
GROUP BY name
ORDER BY 2 DESC
LIMIT 3),
    top_orders AS (SELECT name, count(name), 'order' AS action_type
    FROM pizzeria INNER JOIN menu m on pizzeria.id = m.pizzeria_id
    INNER JOIN person_order po on m.id = po.menu_id
    GROUP BY name  
    ORDER BY 2 DESC
    LIMIT 3)
SELECT * FROM top_visits
UNION ALL
SELECT * FROM top_orders
ORDER BY 3, 2 DESC ; 