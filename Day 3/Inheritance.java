

class Employee{
    int id;
    String name;
    double salary;
    int age;

    void display()
    {
        System.out.println("ID : "+id);
        System.out.println("Name : "+name);
        System.out.println("Salary : "+salary);
        System.out.println("Age : "+age);
    }
}
// extends : to inheri parent class to child class
class SDE extends Employee{
    String techStack;
    int numberOfProject;

    void displaySDE()
    {
        System.out.println("Tech Stack"+techStack);
        System.out.println("Number of project : "+numberOfProject);
    }
}

class Sales extends Employee{
    String clientName;
    int numberOfTarget;

    void displaySales()
    {
        System.out.println("Client Stack"+clientName);
        System.out.println("Number of Target : "+numberOfTarget);
    }
}

class Marketing extends Employee{

}


//types of inheritance
// single - one parent - one child
// multilevel - grandparent - parent - grandchild
// multiple inheritence - two parent having same child
// heirarical inheritence - one class having multiple child
// hybrid inheritence


class Inheritance {
    public static void main(String[] args) {
        
        SDE s1 = new SDE();
        s1.id = 1;
        s1.name = "abc";
        s1.salary = 50000;
        s1.age = 25;
        s1.display();

        Sales sl1 = new Sales();
        sl1.id = 2;
        sl1.name = "xyz";
        sl1.salary = 60000;
        sl1.age = 26;
        sl1.display();
    }
}
