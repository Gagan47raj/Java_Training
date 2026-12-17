class Billing {

    //1.
    static void generateBill(double price, int quantity)
    {
        System.out.println("Subtotal : "+(price*quantity));
    }

    static double generateBill(int quantity, double price)
    {
        return quantity*price;
    }

    static double generateBill(double price)
    {
        return price/100 * 12;
    }

    
    public static void main(String args[])
    {
        generateBill(35.5, 5);

        System.out.println("Subtotal : "+generateBill(5,35.5));

        System.out.println("Tax amount : "+generateBill(35.5));
    }
}
