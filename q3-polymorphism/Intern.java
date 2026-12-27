// Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}

