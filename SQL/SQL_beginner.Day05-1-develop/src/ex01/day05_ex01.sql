SET ENABLE_SEQSCAN TO OFF;
EXPLAIN ANALYZE
SELECT pizza_name, name AS pizzeria_name  FROM menu INNER JOIN pizzeria ON pizzeria.id = menu.pizzeria_id;