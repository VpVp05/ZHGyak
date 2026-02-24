package ZHGyakorlas;

public class Masodfokuegyenlet {
    private double a;
    private double b;
    private double c;

    public Masodfokuegyenlet (double A, double B, double C){
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public String egyenletMegoldas() {
        if (a == 0) return "Az 'a' együttható nem lehet szám.";

        double diszkriminans = Math.pow(b,2) - 4 * a *c;

        if(diszkriminans == 0){
            return String.format("Az egyenlet megoldása: x = " + (-b / 2 * a));
        } else if (diszkriminans > 0) {
            double x1 = -b + Math.sqrt(diszkriminans) / (2 * a);
            double x2 = -b + Math.sqrt(diszkriminans) / (2 * a);
            return "Az egyenlet megoldásai: \nx1 = " + x1 + "\nx2 = " + x2 +" .";
        }
        else{
            double x = -b/(2*a);
            double y = Math.sqrt(Math.abs(diszkriminans)) / (2 * a);
            return String.format("Az egyenlet megoldása: x = %.2f +- %.2fi",x,y);
        }
    }
}
