package Singleton;

public class SimpleSingleton {

    // private static instance variable to hold the single instance
    private static SimpleSingleton instance;

    // private constructor to prevent instantiation from outside
    private SimpleSingleton() {

        System.out.println("SimpleSingleton instance created.");
    }

    public static SimpleSingleton getInstance() {
        if (instance == null) {
            instance = new SimpleSingleton();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Hello from SimpleSingleton!");
    }

}

// SINGLETON PATTERN
// Amaç: Bir sınıftan sadece TEK bir nesne oluşturulmasını garanti eder.
// Neden: Veritabanı bağlantısı, ayarlar, logger gibi pahalı veya paylaşılması
// gereken kaynaklar için bellek ve performans tasarrufu sağlar.
// Nasıl: Constructor private yapılır, getInstance() ile tek instance döndürülür.
