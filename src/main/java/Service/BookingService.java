package Service;

import Entity.Booking;
import Entity.Client;
import Entity.Room;
import Repository.BookingRepository;
import Repository.DBConnection;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class BookingService {
    DBConnection dbConnection = new DBConnection();
    BookingRepository bookingRepository = new BookingRepository();

    public List<Booking> findBooking() {
        String sql = bookingRepository.findBookingSQL();

        try (Connection conn = dbConnection.getDBConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Booking> bookings = new ArrayList<>();
            while (rs.next()) {
                bookings.add(new Booking(
                        new Client(
                                rs.getString("name"),
                                rs.getString("phone_number"),
                                rs.getString("email")
                        ),
                        new Room(
                                rs.getInt("number"),
                                rs.getString("description")
                        ),
                        rs.getTimestamp("date").toInstant()
                ));
            }
            return bookings;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Booking> createBookings(List<Booking> bookings) {
        String sql = bookingRepository.createBookingsSQL();
        try (Connection conn = dbConnection.getDBConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            List<Booking> createdBookings = new ArrayList<>();
            for (Booking booking : bookings) {
                boolean available = isRoomAvailableAt(conn, booking.room().number(), booking.date());
                checkRoomNumber(booking.room().number());
                if (available) {
                    ps.setInt(1, findClientByEmail(conn, booking.client().email()));
                    ps.setInt(2, booking.room().number());
                    ps.setTimestamp(3, Timestamp.from(booking.date()));
                    ps.addBatch();
                    createdBookings.add(booking);
                } else {
                    throw new RuntimeException("Room is not available");
                }
            }
            ps.executeBatch();
            return createdBookings;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void checkRoomNumber(int room_number) {
        if (room_number < 1 && room_number > 9) {
            throw new RuntimeException("Invalid room number(choose one number between 1 to 9)");
        }
    }

    private boolean isRoomAvailableAt(Connection conn, int room_id, Instant date) {
        if (date.isBefore(Instant.now())) {
            throw new RuntimeException("Booking must be after");
        }
        try (PreparedStatement ps = conn.prepareStatement("""
                select client_id, room_id,date from booking
                         where room_id = ? and date >= ?
                         order by date desc limit 1;""")) {
            ps.setInt(1, room_id);
            ps.setTimestamp(2, Timestamp.from(date));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                if (rs.getTimestamp("date").toInstant().isAfter(date)) {
                    return false;
                }
            }
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private int findClientByEmail(Connection conn, String email) {
        String sql = """
                select id from client where email = ? limit 1;""";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
            throw new RuntimeException("Email(=" + email + ") not found");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
