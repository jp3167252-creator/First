class product{
    String name;
    double price;

    public product(String name,double price){
        this.name=name;
        this.price=price;
    }

    public void pr1(){
        System.out.println("name: "+name);
        System.out.println("price: "+price);
    }
}

class medicine extends product{
    String exprdate;

    public medicine(String name,double price,String exprdate){
        super(name, price);
        this.exprdate=exprdate;
    }

    public void pr2(){
        super.pr1();
        System.out.println("expary date: "+exprdate);
    }
}

class sports extends medicine{
    String material;

    public sports(String name,double price,String exprdate,String material){
        super(material, price, exprdate);
        this.material=material;
    }

    public void pr3(){
        super.pr2();
        System.out.println("materials:"+material);
    }
}

public class p3 {
    public static void main(String[] args) {
        medicine md=new medicine("powder", 500, "2025");
        sports sp=new sports("shoes", 1000, "2026", "leather");

        System.out.println("======medicine details========");
        md.pr2();
        System.out.println("=======================================================");
        System.out.println("======sports details========");
        sp.pr3();
    }
    
}

