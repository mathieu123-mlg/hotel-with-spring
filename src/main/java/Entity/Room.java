package Entity;

public record Room(
        int number,
        String description) {

    @Override
    public int number() {
        return number;
    }

    @Override
    public String description() {
        return description;
    }
}
