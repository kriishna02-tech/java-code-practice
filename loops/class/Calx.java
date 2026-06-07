class Calculator{
    // int a,b,c;

    void add(int x,int y){
        System.out.println("sum : "+ x+y);
    }
    void add(int x,int y,int z){
         System.out.println("sum : " + x+y+z);
    }
}

class Calx{
    public static void main(String[] a){
        Calculator c= new Calculator();
        c.add(2,5);
        c.add(2,5,52);
    }
}