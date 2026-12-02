package construction.singleton;

public class TestSingleton {
    public static void main(String[] args) throws InterruptedException {
        Singleton s1 = Singleton.getInstance(8, 3);
        Singleton s2 = Singleton.getInstance(16, 19);
        s1.affiche();
        s2.affiche();
        System.out.println("Difference : " + s1.difference(8, 3));
        Singleton[] refs = new Singleton[2];
        Thread a = new Thread(() -> refs[0] = Singleton.getInstance());
        Thread b = new Thread(() -> refs[1] = Singleton.getInstance());
        a.start(); b.start(); a.join(); b.join();
        boolean unique = s1 == s2 && s1 == refs[0] && s1 == refs[1];
        System.out.println("Meme instance : " + unique);
        if (!unique) throw new AssertionError();
    }
}
