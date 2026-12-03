package sidecourse;

public class Dummy {

    int a;
    int b;


    public Dummy() {
        this(1,2);
    }

    public Dummy(int a, int b) {
        System.out.println("Param const called");
        System.out.println(a);
        System.out.println(b);
        this.a = a;
        this.b = b;
    }


    public static void main(String[] args) {
        Dummy obj = new Dummy();
        Dummy obj1 = new Dummy(2,3);
    }
}
