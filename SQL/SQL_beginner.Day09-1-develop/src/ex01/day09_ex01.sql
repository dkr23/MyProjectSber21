CREATE OR REPLACE FUNCTION fnc_trg_person_update_audit() RETURNS TRIGGER AS $trg_person_up_audit$
BEGIN
    IF (TG_OP = 'UPDATE') THEN INSERT INTO person_audit SELECT CURRENT_TIMESTAMP, 'U', OLD.*;
    END IF;
    RETURN NULL;
END;
$trg_person_up_audit$ LANGUAGE plpgsql;

CREATE TRIGGER trg_person_update_audit
    AFTER UPDATE on person
    FOR EACH ROW EXECUTE FUNCTION fnc_trg_person_update_audit();

UPDATE person SET name = 'Bulat' WHERE id = 10;
UPDATE person SET name = 'Damir' WHERE id = 10;
