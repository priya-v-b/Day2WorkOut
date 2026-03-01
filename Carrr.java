class car{
    private double speed;
    public double  getspeed(){
        System.out.println(speed);
        return speed;
    }
    public void setspeed(double speed){
if(speed<0){
    System.out.println("INVALID");
}
else{
   this.speed=speed;
}
    }
}


public class Carrr {
    public static void main(String[] args) {
        car c1=new car();
        c1.setspeed(-3000.00);
        c1.getspeed();
    }
}
