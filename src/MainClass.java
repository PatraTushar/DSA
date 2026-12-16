
class A {

    int i;

    public A(int i) {

        this.i = i;
    }
}


class B extends A {

    int j;

    public B(int i, int j) {

        super(i);
        this.j = j;
    }
}


class C extends B {

    int k;

    public C(int i, int j, int k) {

        super(i, j);
        this.k = k;

    }
}


public class MainClass {

    public static void main(String[] args) {

        C c = new C(10, 20, 30);
    }


}
