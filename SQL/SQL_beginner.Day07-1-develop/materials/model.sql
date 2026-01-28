create table person
( id bigint primary key ,
  name varchar not null,
  age integer not null default 10,
  gender varchar default 'female' not null ,
  address varchar
  );

alter table person add constraint ch_gender check ( gender in ('female','male') );

insert into person values (1, 'Anna', 16, 'female', 'Moscow');
insert into person values (2, 'Andrey', 21, 'male', 'Moscow');
insert into person values (3, 'Kate', 33, 'female', 'Kazan');
insert into person values (4, 'Denis', 13, 'male', 'Kazan');
insert into person values (5, 'Elvira', 45, 'female', 'Kazan');
insert into person values (6, 'Irina', 21, 'female', 'Saint-Petersburg');
insert into person values (7, 'Peter', 24, 'male', 'Saint-Petersburg');
insert into person values (8, 'Nataly', 30, 'female', 'Novosibirsk');
insert into person values (9, 'Dmitriy', 18, 'male', 'Samara');


create table pizzeria
(id bigint primary key ,
 name varchar not null ,
 rating numeric not null default 0);

alter table pizzeria add constraint ch_rating check ( rating between 0 and 5);

insert into pizzeria values (1,'Pizza Hut', 4.6);
insert into pizzeria values (2,'Dominos', 4.3);
insert into pizzeria values (3,'DoDo Pizza', 3.2);
insert into pizzeria values (4,'Papa Johns', 4.9);
insert into pizzeria values (5,'Best Pizza', 2.3);
insert into pizzeria values (6,'DinoPizza', 4.2);


create table person_visits
(id bigint primary key ,
 person_id bigint not null ,
 pizzeria_id bigint not null ,
 visit_date date not null default current_date,
 constraint uk_person_visits unique (person_id, pizzeria_id, visit_date),
 constraint fk_person_visits_person_id foreign key  (person_id) references person(id),
 constraint fk_person_visits_pizzeria_id foreign key  (pizzeria_id) references pizzeria(id)
 );

insert into person_visits values (1, 1, 1, '2022-01-01');
insert into person_visits values (2, 2, 2, '2022-01-01');
insert into person_visits values (3, 2, 1, '2022-01-02');
insert into person_visits values (4, 3, 5, '2022-01-03');
insert into person_visits values (5, 3, 6, '2022-01-04');
insert into person_visits values (6, 4, 5, '2022-01-07');
insert into person_visits values (7, 4, 6, '2022-01-08');
insert into person_visits values (8, 5, 2, '2022-01-08');
insert into person_visits values (9, 5, 6, '2022-01-09');
insert into person_visits values (10, 6, 2, '2022-01-09');
insert into person_visits values (11, 6, 4, '2022-01-01');
insert into person_visits values (12, 7, 1, '2022-01-03');
insert into person_visits values (13, 7, 2, '2022-01-05');
insert into person_visits values (14, 8, 1, '2022-01-05');
insert into person_visits values (15, 8, 2, '2022-01-06');
insert into person_visits values (16, 8, 4, '2022-01-07');
insert into person_visits values (17, 9, 4, '2022-01-08');
insert into person_visits values (18, 9, 5, '2022-01-09');
insert into person_visits values (19, 9, 6, '2022-01-10');


create table menu
(id bigint primary key ,
 pizzeria_id bigint not null ,
 pizza_name varchar not null ,
 price numeric not null default 1,
 constraint fk_menu_pizzeria_id foreign key (pizzeria_id) references pizzeria(id));

insert into menu values (1,1,'cheese pizza', 900);
insert into menu values (2,1,'pepperoni pizza', 1200);
insert into menu values (3,1,'sausage pizza', 1200);
insert into menu values (4,1,'supreme pizza', 1200);

insert into menu values (5,6,'cheese pizza', 950);
insert into menu values (6,6,'pepperoni pizza', 800);
insert into menu values (7,6,'sausage pizza', 1000);

insert into menu values (8,2,'cheese pizza', 800);
insert into menu values (9,2,'mushroom pizza', 1100);

insert into menu values (10,3,'cheese pizza', 780);
insert into menu values (11,3,'supreme pizza', 850);

insert into menu values (12,4,'cheese pizza', 700);
insert into menu values (13,4,'mushroom pizza', 950);
insert into menu values (14,4,'pepperoni pizza', 1000);
insert into menu values (15,4,'sausage pizza', 950);

insert into menu values (16,5,'cheese pizza', 700);
insert into menu values (17,5,'pepperoni pizza', 800);
insert into menu values (18,5,'supreme pizza', 850);

create table person_order
(
    id bigint primary key ,
    person_id  bigint not null ,
    menu_id bigint not null ,
    order_date date not null default current_date,
    constraint fk_order_person_id foreign key (person_id) references person(id),
    constraint fk_order_menu_id foreign key (menu_id) references menu(id)
);

insert into person_order values (1,1, 1, '2022-01-01');
insert into person_order values (2,1, 2, '2022-01-01');

insert into person_order values (3,2, 8, '2022-01-01');
insert into person_order values (4,2, 9, '2022-01-01');

insert into person_order values (5,3, 16, '2022-01-04');

insert into person_order values (6,4, 16, '2022-01-07');
insert into person_order values (7,4, 17, '2022-01-07');
insert into person_order values (8,4, 18, '2022-01-07');
insert into person_order values (9,4, 6, '2022-01-08');
insert into person_order values (10,4, 7, '2022-01-08');

insert into person_order values (11,5, 6, '2022-01-09');
insert into person_order values (12,5, 7, '2022-01-09');

insert into person_order values (13,6, 13, '2022-01-01');

insert into person_order values (14,7, 3, '2022-01-03');
insert into person_order values (15,7, 9, '2022-01-05');
insert into person_order values (16,7, 4, '2022-01-05');

insert into person_order values (17,8, 8, '2022-01-06');
insert into person_order values (18,8, 14, '2022-01-07');

insert into person_order values (19,9, 18, '2022-01-09');
insert into person_order values (20,9, 6, '2022-01-10');

INSERT INTO menu
VALUES(19, 2, 'greek pizza', 800);
SELECT * FROM menu;

INSERT INTO menu
VALUES((SELECT MAX(id) FROM menu) + 1, (SELECT id FROM pizzeria WHERE name = 'Dominos'), 'sicilian pizza', 900);
SELECT * FROM menu;

INSERT INTO person_visits
VALUES
((SELECT MAX(id) FROM person_visits) + 1, (SELECT id FROM person WHERE name = 'Denis'), 
	(SELECT id FROM pizzeria WHERE name = 'Dominos'), '2022-02-24'),
((SELECT MAX(id) FROM person_visits) + 2, (SELECT id FROm person WHERE name = 'Irina'),
	(SELECT id FROM pizzeria WHERE name = 'Dominos'), '2022-02-24');

SELECT * FROM person_visits;

INSERT INTO person_order
VALUES
((SELECT MAX(id) FROM person_order) + 1, (SELECT id FROM person WHERE name = 'Denis'), 
	(SELECT id FROM menu WHERE pizza_name = 'sicilian pizza'), '2022-02-24'),
((SELECT MAX(id) FROM person_order) + 2, (SELECT id FROm person WHERE name = 'Irina'),
	(SELECT id FROM menu WHERE pizza_name = 'sicilian pizza'), '2022-02-24');

SELECT * FROM person_order;

UPDATE menu
SET price = price * 0.9
WHERE pizza_name = 'greek pizza';

SELECT pizza_name, price FROM menu WHERE id = 19;

INSERT INTO person_order(id, person_id, menu_id, order_date)
SELECT (generate_series(((SELECT MAX(id) FROM person_order) + 1),
((SELECT COUNT(id) FROM person) + (SELECT MAX(id) FROM person_order)))),
(generate_series((SELECT MIN(id) FROM person), (SELECT MAX(id) FROM person))),
((SELECT id FROM menu WHERE pizza_name = 'greek pizza')), ('2022-02-25');

SELECT * FROM person_order;



create table person_discounts
( id bigint primary key ,
  person_id  bigint not null ,
  pizzeria_id bigint not null ,
  discount numeric not null ,
  constraint fk_person_discounts_person_id foreign key (person_id) references person(id),
  constraint fk_person_discounts_pizzeria_id foreign key (pizzeria_id) references pizzeria(id)
); 

insert into person_discounts(id, person_id, pizzeria_id, discount)
Select ROW_NUMBER() OVER () AS id,
	person_id, pizzeria_id,
	CASE
		WHEN COUNT(*) = 1 THEN 10.5
		WHEN COUNT(*) = 2 THEN 22
		ELSE 30
	END AS discounts
	FROM person_order INNER JOIN menu m on m.id = person_order.menu_id
       GROUP BY person_id, pizzeria_id
        ORDER BY 2;
SELECT * FROM person_discounts;

SELECT p.name, pizza_name, price, ROUND(price * (1 - discount / 100), 0) AS discount_price, p2.name AS pizzeria_name
FROM person_discounts
INNER JOIN person_order po on person_discounts.person_id = po.person_id
INNER JOIN person p on p.id = person_discounts.person_id
INNER JOIN menu m on person_discounts.pizzeria_id = m.pizzeria_id AND po.menu_id = m.id
INNER JOIN pizzeria p2 on p2.id = person_discounts.pizzeria_id
ORDER BY 1, 2;

CREATE UNIQUE INDEX idx_person_discounts_unique on person_discounts(person_id, pizzeria_id);

SET ENABLE_SEQSCAN TO OFF;
EXPLAIN ANALYZE
SELECT person_id, pizzeria_id FROM person_discounts;

ALTER TABLE person_discounts
    ADD CONSTRAINT ch_nn_person_id CHECK (person_id IS NOT NULL),
    ADD CONSTRAINT ch_nn_pizzeria_id CHECK (pizzeria_id IS NOT NULL),
    ADD CONSTRAINT ch_nn_discount CHECK (discount IS NOT NULL),
    ALTER COLUMN discount SET DEFAULT 0,
    ADD CONSTRAINT ch_range_discount CHECK ( discount BETWEEN 0 AND 100);
	
COMMENT ON TABLE person_discounts IS 'Таблица с персональными скидками, зависящими от посещения';
COMMENT ON COLUMN person_discounts.id IS 'Id скидки';
COMMENT ON COLUMN person_discounts.person_id IS 'Id клиента';
COMMENT ON COLUMN person_discounts.pizzeria_id IS 'Пиццерия на которую действует персональная скидка';
COMMENT ON COLUMN person_discounts.discount IS 'Персональная скидка в процентах';


CREATE SEQUENCE IF NOT EXISTS seq_person_discounts START 1;

SELECT SETVAL('seq_person_discounts', (SELECT COUNT(id) FROM person_discounts));
ALTER TABLE person_discounts ALTER COLUMN id SET DEFAULT NEXTVAL('seq_person_discounts');

CREATE MATERIALIZED VIEW mv_dmitriy_visits_and_eats AS
(SELECT pz.name FROM pizzeria AS pz
INNER JOIN person_visits pv on pz.id = pv.pizzeria_id
INNER JOIN menu m on pz.id = m.pizzeria_id
INNER JOIN person p on p.id = pv.person_id
WHERE p.name = 'Dmitriy' AND m.price < 800 AND pv.visit_date = '2022-01-08');

SELECT * FROM mv_dmitriy_visits_and_eats;


INSERT INTO person_visits
VALUES ((SELECT MAX(id) FROM person_visits) + 1, (SELECT id FROM person WHERE name = 'Dmitriy'),
        5, '2022-01-08');

REFRESH MATERIALIZED VIEW mv_dmitriy_visits_and_eats;

SELECT * FROM mv_dmitriy_visits_and_eats;