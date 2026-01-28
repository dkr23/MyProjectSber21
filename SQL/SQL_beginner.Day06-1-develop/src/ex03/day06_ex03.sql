CREATE UNIQUE INDEX idx_person_discounts_unique on person_discounts(person_id, pizzeria_id);

SET ENABLE_SEQSCAN TO OFF;
EXPLAIN ANALYZE
SELECT person_id, pizzeria_id FROM person_discounts;