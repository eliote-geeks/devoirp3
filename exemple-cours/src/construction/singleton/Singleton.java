package construction.singleton;

public final class Singleton {
    private static Singleton instance = null;
    public int x;
    public int y;

    private Singleton() { }
    private Singleton(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static Singleton getInstance() {
        if (instance == null) instance = new Singleton();
        return instance;
    }

    public static Singleton getInstance(int x, int y) {
        if (instance == null) instance = new Singleton(x, y);
        return instance;
    }

    public int Somme(int x, int y) { return x + y; }
    public float moyenne(int x, int y) { return (float) Somme(x, y) / 2; }
    public int Produit(int x, int y) { return x * y; }
    public void affiche() {
        System.out.println("x = " + x + ", y = " + y);
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }
}
