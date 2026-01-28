    WITH
    men AS (SELECT pz.name FROM person p INNER JOIN person_visits pv on p.id = pv.person_id
        INNER JOIN pizzeria pz on pz.id = pv.pizzeria_id
        WHERE p.gender = 'male'),
    women AS (SELECT pz.name FROM person p INNER JOIN person_visits pv on p.id = pv.person_id
        INNER JOIN pizzeria pz on pz.id = pv.pizzeria_id
        WHERE p.gender = 'female'),
            prefermen AS (SELECT men.name FROM men 
                            EXCEPT ALL SELECT women.name FROM women),
            preferwomen AS (SELECT women.name FROM women
                            EXCEPT ALL SELECT men.name FROM men)
    SELECT prefermen.name FROM prefermen
    UNION ALL
    SELECT preferwomen.name FROM preferwomen
    ORDER BY 1;