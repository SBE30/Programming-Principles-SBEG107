package package1;

// Slides 31-32
public class Scope {
    int x = 9;

    private void fun1() {
        System.out.println("x in fun1= " + x);
        x++;
    }

    private void fun2() {
        System.out.println("x in fun1= " + x);
    }

    public static void demonstrate() {
        Scope obj1 = new Scope();
        Scope obj2 = new Scope();
        System.out.println("obj1.x= " + obj1.x);
        System.out.println("obj2.x= " + obj2.x);
        System.out.println("for obj1");
        obj1.fun1();
        obj1.fun2();
        System.out.println("for obj2");
        obj2.fun1();
        obj2.fun2();
    }
}
