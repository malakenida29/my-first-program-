public class sushi extends  dish{
    int nbr;
    public sushi(int nb , double p, String n){
        super(p,n);
        nbr=nb;
    }
    public void display(boolean b,boolean c){
        dish.display();
        System.out.println("The number of pieces : "+nbr);
    }
}
