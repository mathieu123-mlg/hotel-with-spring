package Entity;

import java.time.Instant;

public record Booking(
        Client client,
        Room room,
        Instant date) {

    @Override
    public Client client() {
        return client;
    }

    @Override
    public Room room() {
        return room;
    }

    @Override
    public Instant date() {
        return date;
    }
}
