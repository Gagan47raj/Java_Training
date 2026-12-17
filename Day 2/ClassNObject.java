
class Student{
    //data member, properties, feature, attributes
    int id;
    String name;
    float cgpa;
    char grade;
    String dept;

    //behaviour
    boolean isAttendingClass(boolean ans)
    {
        return ans;
    }

    void displayDetails()
    {
        System.out.println("ID : "+id);
        System.out.println("Name : "+name);
        System.out.println("CGPA : "+cgpa);
        System.out.println("Grade : "+grade);
        System.out.println("Department : "+dept);
    }
}

class ClassNObject {
    public static void main(String[] args) {
        
        // syntax
        // className objectName = new className();
        Student s1 = new Student();
        s1.id = 1;
        s1.name = "Raj";
        s1.cgpa = 6.7f;
        s1.grade = 'B';
        s1.dept = "CSE";

        System.out.println("Attending Class : "+s1.isAttendingClass(true));
        s1.displayDetails();

        Student s2 = new Student();

        s2.id = 2;
        s2.name = "Amit";
        s2.cgpa = 7.7f;
        s2.grade = 'A';
        s2.dept = "ECE";

        System.out.println("Attending Class : "+s2.isAttendingClass(false));
        s2.displayDetails();
    }

    // Main class Name will be EmployeeData
    // Create a class having name Employee
    // properties - id, email, name, address, phone, dept
    // behaviour - printDetails(), isLogin()
}
