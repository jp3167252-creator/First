import java.util.Scanner;

public class p4 {
    public double salary(double pb,double da,double hra,double ma,double pf,double it,double pt){

        double gs=pb+hra+da+ma;
        double dd=pf+it+pt;
        return gs-dd;
    }

    public double salary(double pb,double da,double hra,double pf,double it){

        double gs=pb+hra+da;
        double dd=pf+it;
        return gs-dd;
    }

    public double salary(double pb,double da,double hra,double it){

        double gs=pb+hra+da;
        double dd=it;
        return gs-dd;
    }

    public double salary(double pb,double da){

        double gs=pb+da;
        return gs;
    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        p4 empsal=new p4();

         System.out.println("enter your choice: ");
        String role=sc.nextLine();

        switch (role) {
            case "manager":
                System.out.println("enter pass basic: ");
                double pb=sc.nextDouble();

                System.out.println("enter da: ");
                double da=sc.nextDouble();

                System.out.println("enter hra: ");
                double hra=sc.nextDouble();

                System.out.println("enter ma: ");
                double ma=sc.nextDouble();

                System.out.println("enter pf: ");
                double pf=sc.nextDouble();
                
                System.out.println("enter it: ");
                double it=sc.nextDouble();

                System.out.println("enter pt: ");
                double pt=sc.nextDouble();

                double manager=empsal.salary(pb, da, hra, ma, pf, it, pt);

                System.out.println("manager net salary: "+manager);
                break;

            case "executive":
                System.out.println("enter pass basic: ");
                double PB=sc.nextDouble();

                System.out.println("enter da: ");
                double DA=sc.nextDouble();

                System.out.println("enter hra: ");
                double HRA=sc.nextDouble();

                System.out.println("enter pf: ");
                double PF=sc.nextDouble();
                
                System.out.println("enter it: ");
                double IT=sc.nextDouble();

                double executive=empsal.salary(PB,DA,HRA,PF,IT);

                System.out.println("manager net salary: "+executive);
                break;    

            case "jn_executive":
                System.out.println("enter pass basic: ");
                double jn_PB=sc.nextDouble();

                System.out.println("enter da: ");
                double jn_DA=sc.nextDouble();

                System.out.println("enter hra: ");
                double jn_HRA=sc.nextDouble();

                System.out.println("enter it: ");
                double jn_IT=sc.nextDouble();

                double jn_executive=empsal.salary(jn_PB,jn_DA,jn_HRA,jn_IT);

                System.out.println("manager net salary: "+jn_executive);
                break;
        
            case "peon":
                System.out.println("enter pass basic: ");
                double pn_PB=sc.nextDouble();

                System.out.println("enter da: ");
                double pn_DA=sc.nextDouble();

                double peon=empsal.salary(pn_PB,pn_DA);

                System.out.println("manager net salary: "+peon);
                break;

            default:
                System.out.println("enter valid choice");
                break;
        }        
    }
    
}
