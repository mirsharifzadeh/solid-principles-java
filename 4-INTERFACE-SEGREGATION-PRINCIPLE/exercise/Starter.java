// ISP Practice Exercise — starter code. Contractor is forced to fake paid
// leave and health insurance. Split Employee into focused interfaces instead.
// See README.md in this folder for the full task and requirements.

interface Payable {
    double calculateSalary();
}

interface PaidLeaveEligible {
    void takePaidLeave(int days);
}

interface InsuranceEligible {
    void enrollInHealthInsurance();
}

class Contractor implements Payable {
    @Override
    public double calculateSalary() {
        return 5000.0; // flat contract rate
    }
}

class FullTimeEmployee implements Payable, PaidLeaveEligible, InsuranceEligible {

    @Override
    public void enrollInHealthInsurance() {
        System.out.println("The Employee has enrolled in Health Insurance.");
    }

    @Override
    public double calculateSalary() {
        return 2000;
    }

    @Override
    public void takePaidLeave(int days) {
        System.out.println("The Employee has taken paid leave for " + days + " days.");
    }
}

public class Starter {
    static void runPayroll(Payable worker){
        System.out.println("Paying: " + worker.calculateSalary());
    }

    public static void main(String[] args) {

        Contractor worker1 = new Contractor();
        FullTimeEmployee worker2 = new FullTimeEmployee();

        System.out.println("Salary worker1: " + worker1.calculateSalary());
        // worker1.takePaidLeave(2); // Now Worker 1 (Contractor) does not have this method

        System.out.println("Salary worker2: " + worker2.calculateSalary());
        worker2.takePaidLeave(10);
        worker2.enrollInHealthInsurance();

        // Helper Function

        runPayroll(worker1);
        runPayroll(worker2);

    }
}
