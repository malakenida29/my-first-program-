public class pizza extends dish {
    String size;
    String sauce ;
    public pizza(String s, String sa, double p,String n){
        super(p,n);
        size=s;
        sauce=sa;
    }
   public void display( boolean b){
        dish.display();
        System.out.println("The size : "+size+" it's sauce : "+sauce);
    }
}
