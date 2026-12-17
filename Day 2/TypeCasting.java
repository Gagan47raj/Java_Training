class TypeCasting {

    public static void main(String[] args) {
        
    // Converting one type of
    // data type into another

    // int -> float
    // float -> int
    // int -> double

    //Implicit type casting(widening)
    // - automatically done by compiler

    // - normally used to convert 
    // small data type to bigger one

    // - no data loss happen

    // int a = 10;
    // System.out.println(a);
    // float f = a;
    // System.out.println(f);
    
    // long l = a;
    // System.out.println(l);

    //Explicit type casting(narrowing)
    // - manual type converion

    // usually to convert larger data type
    // into smaller one
    // long -> int
    // int -> short
    // double -> float

    // data loss happen
    
    double d = 45.9312313;
    System.out.println("Double : "+d);
    float f = (float) d;
    System.out.println("Float : "+f);
    
    int i = (int) f;
    System.out.println(i);
    }
}
