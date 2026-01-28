SELECT missing_date::date FROM generate_series(timestamp '2022-01-01', date '2022-01-10', '1 day') AS missing_date
LEFT JOIN(SELECT pv.visit_date FROM person_visits pv
WHERE pv.person_id = 1 OR pv.person_id = 2 ) as lj on missing_date = lj.visit_date
WHERE lj.visit_date IS NULL
ORDER BY 1;