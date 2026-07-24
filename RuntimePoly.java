class Employee {
    String name;
    double basesalary;

    public double calculatesalary() {
        return basesalary;
    }

    public void showDetails() {
        System.out.println("Employee Name: " + name + ",Salary: " + calculatesalary());
    }
}

class FullEmployee extends Employee {
    double bonus;

    public double calculatesalary() {
        return basesalary + bonus;
    }
}

class PartEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    public double calculatesalary() {
        return hourlyRate * hoursWorked + basesalary;
    }
}

public class RuntimePoly {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Ajinkya Bhosale ";
        emp.basesalary = 75000;
        emp.showDetails();

        FullEmployee femp = new FullEmployee();
        femp.name = "Abhisheak Bhosale ";
        femp.basesalary = 75000;
        femp.bonus = 10000;
        femp.showDetails();

        PartEmployee pemp = new PartEmployee();
        pemp.name = "Jhon Cena";
        pemp.basesalary = 75000;
        pemp.hourlyRate = 200;
        pemp.hoursWorked = 15;
        // pemp.calculatesalary();
        pemp.showDetails();
    }
}
