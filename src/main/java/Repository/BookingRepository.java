package Repository;

public class BookingRepository {
    public String findBookingSQL() {
        return """
                select c.name, c.phone_number, c.email,
                       r.number, r.description,
                       b.date
                from booking b
                join client c on c.id = b.client_id
                join room r on r.number = b.room_id;""";
    }

    public String createBookingsSQL() {
        return """
                insert into booking (client_id, room_id, date)
                values (?, ?, ?);""";
    }
}
