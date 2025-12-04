import pckg1.Outer;

// Практика 1
public class OtherPackageSubClass extends Outer{
    public void f() {
        Outer o = new Outer();
        Outer.PublicInner pub = o.new PublicInner(); // OK — public
        // o.new PackageInner();   // Ошибка — package-private (другой пакет)
        Outer.ProtectedInner pi = new ProtectedInner(); // OK - наследование
        // o.new PrivateInner();   // Ошибка — private
    }
}
