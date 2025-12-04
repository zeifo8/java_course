package pckg1;

// Практика 1
public class Outer {
    // public inner
    public class PublicInner {
    }

    // protected inner
    protected class ProtectedInner {
        public ProtectedInner() {
        }
    }

    // package-private inner
    class PackageInner {
    }

    // private inner
    private class PrivateInner {
    }
}
