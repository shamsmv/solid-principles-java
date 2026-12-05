// ISP Practice Exercise — starter code. Contractor is forced to fake paid
// leave and health insurance. Split Employee into focused interfaces instead.
// See README.md in this folder for the full task and requirements.

interface Employee {
    double calculateSalary();
}
interface PaidLeave{
    void takePaidLeave(int days);
}
interface HealthInsurance{
    void enrollInHealthInsurance();
}

class Contractor implements Employee {
    public double calculateSalary() {
        return 5000.0; // flat contract rate
    }
}

class FullTimeEmployee implements Employee, PaidLeave, HealthInsurance{
    public double calculateSalary() {
        return 5000.0; // flat contract rate
    }
    public void takePaidLeave(int days) {
        if (days > 0 && days <= 20) {
            System.out.println(days + " days of paid leave approved.");
        } else {
            System.out.println("Invalid leave request.");
        }
    }

    public void enrollInHealthInsurance() {
        System.out.println("Employee successfully enrolled in health insurance.");
    }
}

public class Starter {
    public static void main(String[] args) {
        Employee contractor = new Contractor();
        System.out.println("Salary: " + contractor.calculateSalary());

        Employee fullTimeSalary = new FullTimeEmployee();
        System.out.println("Full-time salary: " + fullTimeSalary.calculateSalary());

        PaidLeave fullTimeLeave = new FullTimeEmployee();
        fullTimeLeave.takePaidLeave(7);

        HealthInsurance fullTimeHealth = new FullTimeEmployee();
        fullTimeHealth.enrollInHealthInsurance();
    }
}
