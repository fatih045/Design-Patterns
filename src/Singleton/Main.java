package Singleton;


public class Main {
    public static void main(String[] args) {

        System.out.println("=== SINGLETON PATTERN DEMO ===\n");

// Test 1: SimpleSingleton
//        System.out.println("--- Test 1: Simple Singleton ---");
//        SimpleSingleton s1 = SimpleSingleton.getInstance();
//        SimpleSingleton s2 = SimpleSingleton.getInstance();
//
//
//
//        System.out.println("s1 ve s2 aynı instance mı? " + (s1 == s2));
//        s1.showMessage();


// Test 2: EagerSingleton
//        System.out.println("=== PROGRAM BAŞLADI ===\n");
//
//        // DİKKAT! Henüz getInstance() çağırmadık ama...
//        System.out.println("--- Eager Singleton Testi ---");
//        System.out.println("Henüz getInstance() çağırmadım!");
//        System.out.println("Ama EagerSingleton zaten oluşturuldu mu? Yukarıya bak!\n");
//
//        // Şimdi alalım
//        EagerSingleton eager1 = EagerSingleton.getInstance();
//        EagerSingleton eager2 = EagerSingleton.getInstance();
//
//        System.out.println("eager1 == eager2? " + (eager1 == eager2));
//        eager1.work();
//
//        // SimpleSingleton ile karşılaştırma
//        System.out.println("\n--- Simple Singleton Testi ---");
//        System.out.println("Şimdi getInstance() çağıracağım:");
//        SimpleSingleton simple1 = SimpleSingleton.getInstance();
//        SimpleSingleton simple2 = SimpleSingleton.getInstance();
//
//        System.out.println("simple1 == simple2? " + (simple1 == simple2));

// Test 3: Thread-Safe Singleton
        System.out.println("\n--- Test 3: Thread-Safe Singleton (Çözüm!) ---");
        Thread t3 = new Thread(() -> {
            ThreadSafeSingleton s = ThreadSafeSingleton.getInstance();
            System.out.println("Thread 3: " + s);
        });

        Thread t4 = new Thread(() -> {
            ThreadSafeSingleton s = ThreadSafeSingleton.getInstance();
            System.out.println("Thread 4: " + s);
        });

        t3.start();
        t4.start();


    }
    }
