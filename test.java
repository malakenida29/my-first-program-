public class test {
    public static void main(String[] args) {
        //dish d1= new dish(100, "Pizza");
        pizza p=new pizza("M","Blache",100,"boisser");
         p.display(true);
         System.out.println();
        // dish d2= new dish(200, "Sushi");
         sushi s=new sushi(5,200,"sushi");
          s.display(false, false);

    }
}
