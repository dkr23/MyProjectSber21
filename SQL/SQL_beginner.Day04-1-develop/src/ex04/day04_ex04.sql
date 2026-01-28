CREATE VIEW v_symmetric_union AS
(WITH RS AS (SELECT p.person_id FROM person_visits p
    LEFT JOIN (SELECT p2.person_id FROM person_visits p2 WHERE p2.visit_date = '2022-01-06') AS lj1 ON p.person_id = lj1.person_id
WHERE p.visit_date = '2022-01-02' AND lj1.person_id IS NULL),
    SR AS (SELECT p.person_id FROM person_visits p
    LEFT JOIN (SELECT p2.person_id FROM person_visits p2 WHERE p2.visit_date = '2022-01-02') AS lj1 ON p.person_id = lj1.person_id
WHERE p.visit_date = '2022-01-06' AND lj1.person_id IS NULL)
SELECT * FROM RS
UNION ALL
SELECT * FROM SR
ORDER BY 1);

SELECT * FROM v_symmetric_union;