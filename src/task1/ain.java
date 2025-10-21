package task1;

interface Interface1 {
    int method1();
}

interface Interface2 extends Interface1 {
    String method2();
}

class Class1 implements Interface1 {
    private int value;

    public Class1(int value) {
        this.value = value;
    }

    public int method1() {
        return value;
    }
}

class Class2 implements Interface2 {
    private String text;
    private Class1 class1;

    public Class2(String text, Class1 class1) {
        this.text = text;
        this.class1 = class1;
    }

    public int method1() {
        return class1.method1();
    }

    public String method2() {
        return text + " - " + class1.method1();
    }
}

public class ain {
    public static void main(String[] args) {
        Class1 class1 = new Class1(42);
        Class2 class2 = new Class2("Result", class1);
        System.out.println("Method1: " + class2.method1());
        System.out.println("Method2: " + class2.method2());
    }
}
//код буде ще і в репозиторії