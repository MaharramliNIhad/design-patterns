package creational;

public class Builder {
    public String name;
    public String surname;
    public Builder name(String name) {
        this.name = name;
        return this;
    }
    public Builder surname(String surname) {
        this.surname = surname;
        return this;
    }
    public Builder build() {
        Builder b = new Builder();
        b.name = name;
        b.surname = surname;
        return b;
    }

    @Override
    public String toString() {
        return "Builder{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Builder b = new Builder().surname("Bob").build();
        System.out.println(b.toString());
    }
}
