WITH
Daymiss AS (SELECT missing_date::date AS Date FROM generate_series(timestamp '2022-01-01', date '2022-01-10', '1 day') AS missing_date),
visit_day AS (SELECT pv.visit_date FROM person_visits AS pv WHERE pv.person_id = 1 OR pv.person_id = 2 ) 
SELECT Daymiss.Date FROM Daymiss LEFT JOIN visit_day vd on Daymiss.Date = vd.visit_date
WHERE vd.visit_date IS NULL;