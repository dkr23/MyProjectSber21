WITH top_visits AS (SELECT name, count(name) AS count, 'visit' AS action_type
    FROM pizzeria INNER JOIN person_visits pv on pizzeria.id = pv.pizzeria_id
GROUP BY name
ORDER BY 2 DESC),
    top_orders AS (SELECT name, count(name) AS count, 'order' AS action_type
    FROM pizzeria INNER JOIN menu m on pizzeria.id = m.pizzeria_id
    INNER JOIN person_order po on m.id = po.menu_id
    GROUP BY name
    ORDER BY 2 DESC)
SELECT top_visits.name, top_visits.count + top_orders.count AS total_count FROM top_visits 
INNER JOIN top_orders ON top_orders.name = top_visits.name
GROUP BY top_visits.name, top_visits.count + top_orders.count
ORDER BY 2 DESC, 1 DESC ;