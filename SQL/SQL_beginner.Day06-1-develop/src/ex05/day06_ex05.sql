COMMENT ON TABLE person_discounts IS 'Таблица с персональными скидками, зависящими от посещения';
COMMENT ON COLUMN person_discounts.id IS 'Id скидки';
COMMENT ON COLUMN person_discounts.person_id IS 'Id клиента';
COMMENT ON COLUMN person_discounts.pizzeria_id IS 'Пиццерия на которую действует персональная скидка';
COMMENT ON COLUMN person_discounts.discount IS 'Персональная скидка в процентах';