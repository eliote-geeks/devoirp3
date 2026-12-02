package construction.singleton;

public class TestSingleton {
    public static void main(String[] args) {
        int som = Singleton.getInstance().Somme(2, 5);
        System.out.println("La somme est : " + som);
        Singleton s1 = Singleton.getInstance(8, 3);
        s1.affiche();
        Singleton s2 = Singleton.getInstance(16, 19);
        s2.affiche();
        System.out.println("Meme instance : " + (s1 == s2));
        if (s1 != s2 || som != 7) throw new AssertionError();
    }
}
