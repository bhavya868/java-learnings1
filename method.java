class Example1 {
    void hello() {
        System.out.print("Hello");

    }
    void add(int a, int b) {
        System.out.println(a + b);
    }

    public static void main(String[] arg) {
        Example1 obj = new Example1();
        obj.add(10,20);
    }
    
}

class Example3 {
    int getNumber() {
        return 10;
    }
    public static void main(String[] args) {
        Example3 obj = new Example3();
        int result = obj.getNumber();
        System.out.println(result);
    }
}

class Example5 {
static void staticMethod() {
    System.out.println("I am static");
}

void instancemethod() {
    System.out.println("I am instance");
}

public static void main(String[] args) {
    staticMethod();

    Example5 obj = new Example5();
    obj.instancemethod();
 }
}
