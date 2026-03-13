package Entity;

public record Client(
        String name,
        String phone_number,
        String email) {

    @Override
    public String name() {
        return name;
    }

    @Override
    public String phone_number() {
        return phone_number;
    }

    @Override
    public String email() {
        return email;
    }
}
