package BuilderDesignPattern;

public class Employee {
    private String name;
    private int age;
    private String role;
    private String location;
    private boolean active;

    private Employee(Builder builder) {
        this.name = builder.name;

    }

    public static class Builder {

        private String name;
        private int age;
        private String role;
        private String location;
        private boolean active;

        
        
        
        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Builder setRole(String role) {
            this.role  = role;
            return this;
        }

        public Builder setActive(boolean active) {
            this.active = active;
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
       


    }

    @Override
    public String toString() {
        return "Employee [name=" + name + ", age=" + age + ", role=" + role + ", location=" + location + ", active="
                + active + "]";
    }

    

}
