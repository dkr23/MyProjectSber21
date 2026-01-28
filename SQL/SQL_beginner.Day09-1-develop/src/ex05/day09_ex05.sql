DROP FUNCTION fnc_persons_male(); --удаление функции из 04 
DROP FUNCTION fnc_persons_female();-- удаление функции из 04

CREATE OR REPLACE FUNCTION fnc_persons(IN pgender varchar DEFAULT 'female') RETURNS TABLE (id bigint,
			   name varchar,
			   age bigint,
			   gender varchar,
			   address varchar) AS $persons$
    SELECT * FROM person WHERE pgender = person.gender;
$persons$ LANGUAGE SQL;

select *
from fnc_persons(pgender := 'male');

select *
from fnc_persons();
