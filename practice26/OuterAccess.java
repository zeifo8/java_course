// Практика 3
public class OuterAccess {
    public class Inner {
        private String privateInner = "privateInner";
        private void privateInnerMethod() {
            System.out.println("privateInnerMethod");
        }
    }

    public void outerCanAccess() {
        Inner i = new Inner();
        // Outer имеет доступ к private членов Inner
        System.out.println("inner secret: " + i.privateInner);
        i.privateInnerMethod();
    }

    public static void main(String[] args) {
        new OuterAccess().outerCanAccess();
    }
}
