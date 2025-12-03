package pckg1;

public class ClassA {
    private int privateField = 1;
    int defaultField = 2; // package-private 
    protected int protectedField = 3;
    public int publicField = 4;

    private void privateMethod() { System.out.println("ClassA.privateMethod()"); }
    void defaultMethod() { System.out.println("ClassA.defaultMethod()"); }
    protected void protectedMethod() { System.out.println("ClassA.protectedMethod()"); }
    public void publicMethod() { System.out.println("ClassA.publicMethod()"); }

    public void printFromClassA() {
        System.out.println("Inside ClassA");
        System.out.println("privateField = " + privateField);
        System.out.println("defaultField = " + defaultField);
        System.out.println("protectedField = " + protectedField);
        System.out.println("publicField = " + publicField);
        privateMethod(); 
        defaultMethod(); 
        protectedMethod(); 
        publicMethod();
    }
}
