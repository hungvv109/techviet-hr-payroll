import java.util.Scanner;

public abstract class Employee extends Company implements Taxable {

  private String id; // ID0001, ID0100, ID0099
  private String name;
  private int hireYear;
  private double baseSalary;
  private int totalEmployee = 0;
  public static final double MIN_WAGE = 3_000_000;

  public Employee() {}

  public Employee(String id, String name, int hireYear) {
    this.id = id;
    this.name = name;
    this.hireYear = hireYear;
  }

  public Employee(String id, String name, int hireYear, double baseSalary) {
    this.id = id;
    this.name = name;
    this.hireYear = hireYear;
    this.baseSalary = baseSalary;
  }

  public String getId() {
    return id;
  }

  public boolean setId(String id) {
    id = id.trim();
    if (id.matches("^ID[0-9]{4}$") && checkDuplicateId(id)) {
      this.id = id;
      return true;
    }
    return false;
  }

  public void inputId(Scanner scanner) {
    while (true) {
      System.out.print("Enter ID (Form: IDxxxx): ");
      scanner.nextLine();
      String id = scanner.next();

      if (setId(id)) {
        System.out.println("Valid ID!");
        break;
      }
      System.out.println("Invalid ID! Please enter again.");
    }
  }

  public String getName() {
    return name;
  }

  public boolean setName(String name) {
    name = name.trim();
    if (!name.isEmpty()) {
      this.name = name;
      return true;
    }
    return false;
  }

  public void inputName(Scanner scanner) {
    while (true) {
      System.out.print("Enter name: ");
      scanner.next();
      String name = scanner.nextLine();

      if (setName(name)) {
        System.out.println("Valid Name!");
        break;
      }
      System.out.println("Invalid Name! Please enter again.");
    }
  }

  public int getHireYear() {
    return hireYear;
  }

  public void setHireYear(int hireYear) {
    this.hireYear = hireYear;
  }

  public double getBaseSalary() {
    return baseSalary;
  }

  public void setBaseSalary(double baseSalary) {
    this.baseSalary = Math.max(baseSalary, MIN_WAGE);
  }

  public int getTotalEmployee() {
    return totalEmployee;
  }

  public void setTotalEmployee(int totalEmployee) {
    this.totalEmployee = totalEmployee;
  }

  public abstract double calculateMonthlySalary();
}
