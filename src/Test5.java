public class Test5 {
    public static void main(String[] args) {
        B b = new B();
        C c = new C();
        A a1 = new A();
        A a2 = new B();
        A a3 = new C();
        b.abc();
        c.abc();
        c.abc(5);
        a1.abc();
        a2.abc();
        a3.abc();

    }
}
