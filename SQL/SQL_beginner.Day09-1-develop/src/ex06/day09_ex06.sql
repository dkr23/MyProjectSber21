CREATE OR REPLACE FUNCTION fnc_person_visits_and_eats_on_date(pperson varchar DEFAULT 'Dmitriy',pprice numeric DEFAULT 500,
pdate date DEFAULT '2022-01-08') RETURNS TABLE (pizname varchar) AS $$
    BEGIN RETURN QUERY
    SELECT p.name AS pizzeria_name FROM person INNER JOIN person_order po on person.id = po.person_id
             INNER JOIN menu m on m.id = po.menu_id INNER JOIN person_visits pv on person.id = pv.person_id
             INNER JOIN pizzeria p on p.id = m.pizzeria_id
             WHERE pperson = person.name AND pprice > m.price AND pdate = pv.visit_date;
    END;
$$ LANGUAGE plpgsql;

select *
from fnc_person_visits_and_eats_on_date(pperson := 'Anna',pprice := 1300,pdate := '2022-01-01');

select * from fnc_person_visits_and_eats_on_date(pprice := 800);