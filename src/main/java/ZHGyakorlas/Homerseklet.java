package ZHGyakorlas;

import java.util.Random;

public class Homerseklet {
    private final int[] tomb;

    public Homerseklet(int meret){
        tomb = new int[meret];
        tombFeltoltes();
    }

    public void tombFeltoltes(){
        Random random = new Random();
        int alsotartomany = -30, felsotartomany = 150;
        for (int i = 0; i < tomb.length; i++) {
            tomb[i] = random.nextInt(alsotartomany,felsotartomany);
        }
    }

    public String halmazállapotok(int tombErtek){
        /*if(tombErtek < 0) return "jég";
        else if (tombErtek <= 10) return "víz";
        else return "gőz";*/
        return (tombErtek < 0) ? "jég" : ((tombErtek <= 100)) ? "víz":"gőz";

    }
    public double atlag() {
        int osszeg = 0;

        for (int j : tomb) {
            osszeg += j;
        }
        return (double)osszeg / tomb.length;
    }

    public int atlagalattiDB(){
        double atlag = atlag();
        int db = 0;

        for(var tombErtek : tomb){
            if(tombErtek < atlag) db++;
        }

        return db;
    }

    public int[] atlagalattiTomb(){
        int db = atlagalattiDB();
        double atlag = atlag();
        int[] Atlagalattiak = new int[db];
        int index = 0;
        for (int tombErtek : tomb){
            if(tombErtek < atlag) Atlagalattiak[index++] = tombErtek;
        }
        return Atlagalattiak;
    }
}
