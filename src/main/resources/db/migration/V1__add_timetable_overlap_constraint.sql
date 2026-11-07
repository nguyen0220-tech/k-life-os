CREATE EXTENSION IF NOT EXISTS btree_gist;

ALTER TABLE timetable
    ADD CONSTRAINT ex_timetable_date_overlap
        EXCLUDE USING gist (
        user_id WITH =,
        daterange(start_date, end_date, '[]') WITH &&
        );