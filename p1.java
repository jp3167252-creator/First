class pen{
    String name;
    String type;

    public void write(){
        System.out.println("pen called");
    }
    public void name(){
        System.out.println(this.name);
    }
    public void type(){
        System.out.println(this.type);

}
}
public class p1 {

    public static void main(String[] args) {
        pen p1=new pen();
        p1.name="panatonic";
        p1.type="gelpen";
         p1.name();
         p1.type();
    }
}