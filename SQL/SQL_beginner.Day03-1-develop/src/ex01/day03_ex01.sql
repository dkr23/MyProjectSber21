SELECT menu.id FROM menu 
LEFT JOIN (SELECT menu_id FROM person_order po) AS lj on menu.id = lj.menu_id
WHERE lj.menu_id IS NULL
ORDER BY 1;