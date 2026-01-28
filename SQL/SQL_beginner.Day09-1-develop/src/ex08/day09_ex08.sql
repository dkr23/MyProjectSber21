CREATE OR REPLACE FUNCTION fnc_fibonacci(pstop numeric DEFAULT 10)
    RETURNS SETOF bigint AS $fib$
    WITH RECURSIVE fib(a, b) AS
        (VALUES (0,1) UNION ALL  SELECT b, (a+b) AS a FROM fib WHERE  b < pstop)
    SELECT a FROM fib;
    $fib$
LANGUAGE SQL;

select * from fnc_fibonacci(100);
select * from fnc_fibonacci();