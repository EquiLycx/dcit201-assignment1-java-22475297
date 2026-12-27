// Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q2

public class IntercityBus extends Vehicle {
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        if (company == null || company.isBlank()) {
            throw new IllegalArgumentException("Company cannot be blank.");
        }
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}

