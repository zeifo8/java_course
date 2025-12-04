package pckg1;

// Практика 1
public class SamePackage {
    void f() {
        Outer o = new Outer();

        // non-static inner: нужно внешнее экземплярное привязка
        Outer.PublicInner pub = o.new PublicInner();        // OK
        Outer.ProtectedInner prot = o.new ProtectedInner(); // OK (тот же пакет)
        Outer.PackageInner pack = o.new PackageInner();     // OK (тот же пакет)
        // Outer.PrivateInner priv = o.new PrivateInner(); // Ошибка: private
    }
}
