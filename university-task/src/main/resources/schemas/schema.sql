CREATE TABLE public.students(

id uuid primary key,
full_name varchar not null,
age int not null,
email varchar unique not null,
password varchar not null,
is_login boolean not null,
score float,
final_score float
);

alter table public.students add column created_at timestamp;
UPDATE public.students SET is_archived = false WHERE is_archived IS NULL;

CREATE TABLE IF NOT EXISTS addresses
(
    id               UUID PRIMARY KEY,
    country          VARCHAR(30) NOT NULL,
    governance       VARCHAR(30) NOT NULL,
    city             VARCHAR(30) NOT NULL,
    street           VARCHAR     NOT NULL,
    building_number  INT         NOT NULL,
    floor_number     INT         NOT NULL,
    apartment_number INT         NOT NULL
);

ALTER TABLE students
    ADD COLUMN IF NOT EXISTS address_id UUID;

ALTER TABLE students
    ADD CONSTRAINT fk_address_addressId
        FOREIGN KEY (address_id) REFERENCES addresses (id);

INSERT INTO addresses
VALUES (gen_random_uuid(), 'Arab Republic of Egypt', 'Cairo', 'New Cairo', 'Gamal Abdelnasser', 100, 1, 1);
