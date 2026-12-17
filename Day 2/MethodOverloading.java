
class MethodOverloading {

    // static void add()
    // {
    //     System.out.println("Add");
    // }

    static void add(int a, int b)
    {
        System.out.println("Sum : "+(a+b));
    }

    static void add(int a, float b)
    {
        System.out.println("Sum : "+(a+b));
    }

    public static void main(String[] args) {
        
        add(5,5);
        add(10,10.5f);
    }


    // create a class Billing having 
    // method generateBill()
    // handling three different cases

    // 1. print the subtotal
    // price * quantity without return type
    // and taking parameter price(double) and quantity

    // 2. return the subtotal
    // and print it via main function

    // 3. return the final amount after
    // appying 12% gst

}
