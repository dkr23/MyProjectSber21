--S1 
BEGIN TRANSACTION ISOLATION LEVEL REPEATABLE READ;

--S2
BEGIN;
SET TRANSACTION ISOLATION LEVEL REPEATABLE READ;

--S1 
SELECT * FROM pizzeria WHERE name = 'Pizza Hut';

--S2
SELECT * FROM pizzeria WHERE name = 'Pizza Hut';

--S1
UPDATE pizzeria SET rating = 4 WHERE name = 'Pizza Hut';

--S2
UPDATE pizzeria SET rating = 4 WHERE name = 'Pizza Hut';

--S1
COMMIT;

--S2
COMMIT;

--S1
SELECT * FROM pizzeria WHERE name = 'Pizza Hut';

--S2
SELECT * FROM pizzeria WHERE name = 'Pizza Hut';