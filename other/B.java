package other;
public class B extends A{
    public B(){
        super();
        System.out.println("in B");
    }
    public B(int a){
        this();
        System.out.println("in B int");
    }
    public void show(){
        System.out.println("in B show");
    }
}