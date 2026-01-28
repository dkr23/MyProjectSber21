SELECT order_date, CONCAT(name, ' (age:', age, ')') AS person_information FROM person_order
    INNER JOIN person p on p.id = person_order.person_id
ORDER BY 1, 2;