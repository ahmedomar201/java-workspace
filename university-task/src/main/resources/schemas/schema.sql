CREATE TABLE public.students(

id uuid primary key,
full_name varchar not null,
age int not null,
email varchar unique not null,
password varchar not null,
is_login boolean not null,
score float,
final_score float

)

alter table public.students add column created_at timestamp;
UPDATE public.students SET is_archived = false WHERE is_archived IS NULL;