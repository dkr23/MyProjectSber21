SELECT address, ROUND(MAX(age::numeric)-(MIN(age::numeric) / MAX(age::numeric)),2) AS formula ,ROUND(AVG(age),2) AS average,  MAX(age) - (MIN(age) / MAX(age)) >  AVG(age) AS comparison FROM person
group by address
ORDER BY 1;
