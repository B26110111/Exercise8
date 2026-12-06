package Main.java;

public class Main {

    public static void main(String[] args) {

        // TODO 1: Upcasting ile nesneleri oluşturma

        Gonderi g1 = new StandartGonderi("TR1001", 2.5, 3);

        Gonderi g2 = new EkspresGonderi("TR1002", 1.2, "Yüksek");

        Gonderi g3 = new StandartGonderi("TR1003", 4.0, 5);


        // TODO 2: Nesneleri diziye yerleştirme

        Gonderi[] gonderiler = {g1, g2, g3};


        // TODO 3: Normal for döngüsü

        for (int i = 0; i < gonderiler.length; i++) {

            // TODO 4: Gönderi bilgilerini yazdırma

            gonderiler[i].bilgileriYazdir();


            // TODO 5: Gönderimi başlatma

            GonderiIslem.gonderimiBaslat(gonderiler[i]);


            // TODO 6: Ayırıcı çizgi

            System.out.println("--------------------");
        }
    }
}
            
    
        
    




