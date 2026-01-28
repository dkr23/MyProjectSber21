SELECT name, count(person_id) AS count_of_visit FROM person
INNER JOIN person_visits pv on  person.id = pv.person_id 
GROUP BY person_id, person.name
HAVING count(person_id) > 3;