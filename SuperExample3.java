class Employee {
    String Company;

    Employee(String Company) {
        this.Company = Company;
    }

    void getDetails() {
        System.out.println("Company name is : " + Company);
    }

}

class Manager extends Employee {
    String name;

    Manager(String name, String Company) {
        super(Company);
        this.name = name;
    }

    void getDetails() {
        super.getDetails();
        System.out.println("Manager name is : " + name);
    }

}

public class SuperExample3 {
    public static void main(String[] args) {
        Manager m = new Manager("Ajinkya", "Google");
        m.getDetails();

    }
}
