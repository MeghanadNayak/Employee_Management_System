package models;

public class Employee {
    private long Id;
    private String name;
    private String department;
    private String designation;
    private int salary;
    private String contact;

    public Employee(long id, String name, String department, String designation, int salary, String contact) {
        Id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.contact = contact;
    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return "Employee{ " +
                "Id = " + Id +
                ", name = '" + name + '\'' +
                ", department = '" + department + '\'' +
                ", designation = '" + designation + '\'' +
                ", salary = " + salary +
                ", contact = '" + contact + '\'' +
                '}';
    }
}
