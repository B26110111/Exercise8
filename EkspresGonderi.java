package Main.java;

public class EkspresGonderi extends Gonderi {

    private String oncelik;

    // Constructor
    public EkspresGonderi(String takipNo, double agirlik, String oncelik) {

        super(takipNo, agirlik);

        this.oncelik = oncelik;
    }

 
    @Override
    public void gonder() {

        System.out.println("Ekspres gönderi: Öncelik " + oncelik + ".");
    }
}

