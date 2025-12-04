import pckg1.Outer;

// Практика 1
public class OtherPackage {
    void f() {
        Outer o = new Outer();
        Outer.PublicInner pub = o.new PublicInner(); // OK — public
        // o.new PackageInner();   // Ошибка — package-private (другой пакет)
        // o.new ProtectedInner(); // Ошибка — protected недоступен вне пакета (если мы не наследуем)
        // o.new PrivateInner();   // Ошибка — private
    }
}
