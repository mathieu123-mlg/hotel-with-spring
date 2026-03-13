\c hotel;
create table if not exists client
(
    id           int primary key,
    name         varchar(100),
    phone_number varchar(20),
    email        varchar(100)
);


create table if not exists room
(
    number      int primary key,
    description varchar
);

create table if not exists booking
(
    client_id int references client (id),
    room_id   int references room (number),
    date      timestamp without time zone default current_timestamp
);
