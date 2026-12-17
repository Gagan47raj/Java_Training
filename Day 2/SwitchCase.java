
import java.util.Scanner;

class SwitchCase{
    public static void main(String args[])
    {
        //Switch-case
        //why??
        // 
        Scanner sc = new Scanner(System.in);
        String day = sc.next();

        switch(day) {
            case "Monday":
                System.out.println("Working Day 1");
                break;
            
            case "Tuesday":
                System.out.println("Working Day 2");
                break;

            case "Wednesday":
                System.out.println("Working Day 3");
                break;

            case "Thursday":
                System.out.println("Working Day 4");
                break;

            case "Friday":
                System.out.println("First Weekend");
                break;

            case "Satuday":
                System.out.println("Second Weekend");
                break;

            case "Sunday":
                System.out.println("Last Weekend");
                break;

            default:
                System.out.println("Invalid Input");
                break;
        }
    }
}