insert into client (id, name, phone_number, email)
values (1, 'Mathieu', '038 93 613 34', 'mathieu.user24@gmail.com'),
       (2, 'Melissa', '038 11 111 11', 'melissa@gmail.com'),
       (3, 'Lucka', '038 22 222 22', 'lucka@gmail.com')
on conflict (id)
    do update
    set name         = excluded.name,
        phone_number = excluded.phone_number,
        email        = excluded.email;

insert into room (number, description)
values (1, null),
       (2, null),
       (3, null),
       (4, null),
       (5, null),
       (6, null),
       (7, null),
       (8, null),
       (9, null)
on conflict (number) do update set description = excluded.description;

insert into booking (client_id, room_id, date)
values (1, 1, default);