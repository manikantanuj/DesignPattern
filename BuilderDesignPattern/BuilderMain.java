package BuilderDesignPattern;

public class BuilderMain {
    public static void main(String[] args) {
        Employee emp1 = new Employee.Builder().
        setName("ANUJ").
        setAge(23).
        setActive(true).
        setRole("NOP").build();
    }

    Employee emp2 = new Employee.Builder().setName("Anuj").build();
}
