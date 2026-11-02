public class Payroll {
    private abstract static class Employee {
        private final String name;
        private final String id;

        Employee(String name, String id) {
            this.name = name;
            this.id = id;
        }

        abstract double monthlySalary();

        String getName() {
            return name;
        }

        String getId() {
            return id;
        }
    }

    private static final class FullTime extends Employee {
        private final double salary;

        FullTime(String name, String id, double salary) {
            super(name, id);
            this.salary = salary;
        }

        @Override
        double monthlySalary() {
            return salary;
        }
    }

    private static final class PartTime extends Employee {
        private final double hours;
        private final double rate;

        PartTime(String name, String id, double hours, double rate) {
            super(name, id);
            this.hours = hours;
            this.rate = rate;
        }

        @Override
        double monthlySalary() {
            return hours * rate;
        }
    }

    private static final class Intern extends Employee {
        private final double stipend;

        Intern(String name, String id, double stipend) {
            super(name, id);
            this.stipend = stipend;
        }

        @Override
        double monthlySalary() {
            return stipend;
        }
    }

    public static void main(String[] args) {
        Employee[] employees = {
            new FullTime("Asha", "E01", 50000),
            new PartTime("Dev", "E02", 80, 300),
            new Intern("Ira", "E03", 12000)
        };
        double total = 0;
        for (Employee employee : employees) {
            double salary = employee.monthlySalary();
            total += salary;
            System.out.println(employee.getName() + " (" + employee.getId() + "): " + salary
                    + (employee instanceof Intern ? " (intern stipend)" : ""));
        }
        System.out.println("Total payroll: " + total);
    }
}