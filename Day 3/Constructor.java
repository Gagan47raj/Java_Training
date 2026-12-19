
class Employee{
    int id;
    String name;
    double salary;
    int age;

    //default constructor or non parameterized
    public Employee() {
        System.out.println("Employee object is created!!");
    }

    //parameterized constructor
    // Employee(int i, String n, double s, int a)
    // {
    //     id = i;
    //     name = n;
    //     salary = s;
    //     age = a;
    // }
    public Employee(int id, String name, double salary, int age) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.age = age;
    }

    public void display()
    {
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
        System.out.println("ID : "+id);
        System.out.println("Salary : "+salary);
    }
}


class Constructor {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        
        Employee e2 = new Employee(2,"Raj",50000, 23);

        e2.display();

    }
}
