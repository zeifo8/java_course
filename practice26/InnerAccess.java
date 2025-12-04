// Практика 2
public class InnerAccess {
    private int privateOuter = 42;

    private void privateOuterMethod() {
        System.out.println("privateOuterMethod: " + privateOuter);
    }

    public class Inner {
        public void show() {
            // Доступ к private полю и private методу Outer
            System.out.println("Outer.privateOuter = " + privateOuter);
            privateOuterMethod();
        }
    }

    public static void main(String[] args) {
        InnerAccess o = new InnerAccess();
        InnerAccess.Inner in = o.new Inner();
        in.show(); // выведет secret и вызовет secretMethod
    }
}
