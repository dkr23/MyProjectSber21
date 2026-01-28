CREATE OR REPLACE FUNCTION fnc_persons_female() RETURNS TABLE (id bigint,
			   name varchar,
			   age bigint,
			   gender varchar,
			   address varchar) AS $persons_female$
    SELECT * FROM person WHERE person.gender = 'female';
$persons_female$ LANGUAGE SQL;

CREATE OR REPLACE FUNCTION fnc_persons_male() RETURNS TABLE (id bigint,
			   name varchar,
			   age bigint,
			   gender varchar,
			   address varchar) AS $persons_female$
    SELECT * FROM person WHERE person.gender = 'male';
$persons_female$ LANGUAGE SQL;

SELECT * FROM fnc_persons_male();
SELECT * FROM fnc_persons_female();
