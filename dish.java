public class dish {
    static double price;
    static String name;
    public dish(double p ,  String n){
        price=p;
        name=n;
    }
    public  static void display(){
        System.out.println("The name : "+name+" , it's price : "+price);
    }
}
