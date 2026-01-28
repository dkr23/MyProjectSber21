--S1
BEGIN;
SELECT rating FROM pizzeria WHERE name = 'Pizza Hut';
UPDATE pizzeria SET rating = 4 WHERE name = 'Pizza Hut';

--S2
BEGIN;
SELECT rating FROM pizzeria WHERE name = 'Pizza Hut';
UPDATE pizzeria SET rating = 3.6 WHERE name = 'Pizza Hut';

--S1
COMMIT;

--S2
COMMIT;

--S1
SELECT rating FROM pizzeria WHERE name = 'Pizza Hut';

--S2
SELECT rating FROM pizzeria WHERE name = 'Pizza Hut';
