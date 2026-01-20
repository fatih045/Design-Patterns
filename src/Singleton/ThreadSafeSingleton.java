package Singleton;


// double checked locking ile thread safe singleton
public class ThreadSafeSingleton {

    private static  volatile ThreadSafeSingleton instance=null;


    private ThreadSafeSingleton() {
        System.out.println("ThreadSafeSingleton instance created.");
    }

    public static ThreadSafeSingleton getInstance() {
        // 1. KONTROL (Kilit yok - hızlı!)
        if (instance == null) {
            // 2. KİLİTLEME (Sadece ilk oluşturmada)
            synchronized (ThreadSafeSingleton.class) {
                // 3. KONTROL (Kilit içinde tekrar kontrol)
                // Neden? Bekleme sırasında başka thread oluşturmuş olabilir
                if (instance == null) {
                    instance = new ThreadSafeSingleton();
                }
            }
        }
        return instance;
    }

}
// THREAD-SAFE SINGLETON (Double-Checked Locking)
// Amaç: Çok thread'li ortamlarda bile tek instance garantisi.
// Sorun: 2 thread aynı anda "instance null mu?" derse, ikisi de oluşturur!
// Çözüm: synchronized ile kilitle. Ama her seferinde kilitlemek YAVAŞ!
// Akıllı Çözüm: Önce kilitsiz kontrol (hızlı), gerekirse kilitle (güvenli).
// volatile: Thread'ler arası görünürlük - yarım nesne görünmesin!
