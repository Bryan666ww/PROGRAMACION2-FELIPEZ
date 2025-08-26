import java.util.Scanner;

public class tarea2 {

    static class EcuacionLineal {
        private double a,b,c;

        public EcuacionLineal(double a,double b,double c){
            this.a=a; this.b=b; this.c=c;
        }

        public double getDiscriminante(){
            return b*b-4*a*c;
        }

        public double getRaiz1(){
            double d=getDiscriminante();
            if(d>=0) return (-b+Math.sqrt(d))/(2*a);
            return 0;
        }

        public double getRaiz2(){
            double d=getDiscriminante();
            if(d>=0) return (-b-Math.sqrt(d))/(2*a);
            return 0;
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Ingrese a,b,c: ");
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        double c=sc.nextDouble();

        EcuacionLineal ecuacion=new EcuacionLineal(a,b,c);
        double d=ecuacion.getDiscriminante();

        if(d>0){
            System.out.println("La ecuacion tiene dos raices "+ecuacion.getRaiz1()+" y "+ecuacion.getRaiz2());
        } else if(d==0){
            System.out.println("La ecuacion tiene una raiz "+ecuacion.getRaiz1());
        } else {
            System.out.println("La ecuacion no tiene raices reales");
        }

        sc.close();
    }
}
