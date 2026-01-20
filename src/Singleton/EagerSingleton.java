package Singleton;


// ThreadSafe Eager Initialization Singleton
public class EagerSingleton {


    private  static  final  EagerSingleton INSTANCE = new EagerSingleton();



    private  EagerSingleton() {
        System.out.println("EagerSingleton instance created.");
    }

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }
    public void work() {
        System.out.println("EagerSingleton çalışıyor!");
    }
}



//  lazy den farkı program  başlarken hemen oluşturulur

//pizza anolojisi
// eager : pizzayı baştan yapıp hazır bekletmek
// lazy : sipariş gelince yapmak

//gerçek hayatta ayarlar olabilir her zaman lazım olur hemen oluşturmak mantıklı olabilir