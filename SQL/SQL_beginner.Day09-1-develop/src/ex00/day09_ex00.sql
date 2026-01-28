CREATE TABLE person_audit(
    created timestamp with time zone NOT NULL DEFAULT (CURRENT_TIMESTAMP),
    type_event char(1) CONSTRAINT ch_type_event CHECK (type_event IN ('I', 'U', 'D')) DEFAULT 'I' NOT NULL,
    row_id BIGINT NOT NULL,
    name varchar,
    age integer,
    gender varchar,
    address varchar
);

CREATE OR REPLACE FUNCTION fnc_trg_person_insert_audit() RETURNS TRIGGER AS $trg_person_insert_audit$
BEGIN
    IF (TG_OP = 'INSERT') THEN INSERT INTO person_audit SELECT CURRENT_TIMESTAMP, 'I', NEW.*;
    END IF;
    RETURN NULL;
END;
$trg_person_insert_audit$ LANGUAGE plpgsql;

CREATE TRIGGER trg_person_insert_audit
    AFTER INSERT on person
    FOR EACH ROW EXECUTE FUNCTION fnc_trg_person_insert_audit();

INSERT INTO person(id, name, age, gender, address) VALUES (10,'Damir', 22, 'male', 'Irkutsk'); 
