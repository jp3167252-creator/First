import java.util.Scanner;

abstract class proto1 {
    abstract void posnav(int num);
    abstract void oddevn(int num);
    abstract void armtstrom(int num);
    
} 
class defi1 extends proto1{

    void posnav(int num){
        if (num>0) {
            System.out.println("positive");
        }
        else if (num<0) {
            System.out.println("negative");
        }
        else{
            System.out.println("zero");
        }
    }

    void oddevn(int num){
        if (num%2==0) {
            System.out.println("even number: "+num);
        }
        else{
            System.out.println("odd number: "+num);
        }
    }

    void armtstrom(int num){
        int or=num,sum=0;
        int length=String.valueOf(num).length();

        while (num!=0) {
            int digit=num%10;
            sum+=Math.pow(digit,length);
            num/=10;
        }
        if (or==sum) {
            System.out.println("num is armstrom");
        }
        else{
            System.out.println("num is not armstrom");
        }
    }
}
public class p2 {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        defi1 obj=new defi1();

        while (true) {
            System.out.println("======= menu========");
            System.out.println("1.positive & negative");
            System.out.println("2.odd even");
            System.out.println("3.Armstrom");

             System.out.println("enter choice :");
             int ch=sc.nextInt();

             System.out.println("enter number :");
             int num=sc.nextInt();


             switch (ch) {
                case 1:
                    obj.posnav(num);
                    break;

                case 2:
                    obj.oddevn(num);      
                    break;

                case 3:
                    obj.armtstrom(num);
             
                default:
                    System.out.println("enter valid number");
                    break;
             }
        }

    }
    
}
