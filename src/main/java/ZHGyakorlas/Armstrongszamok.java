package ZHGyakorlas;

public class Armstrongszamok {
    private int szamjegyekSzama(int szam){
        if (szam == 0) return 1;

        szam = Math.abs(szam);
        int db = 0;

        while(szam > 0){
            szam /= 10;
            db++;
        }
        return(int) (Math.log10(Math.abs(szam))+1 );
    }
    public boolean armstrongSzamE (int N){
    int eredetiSzam = N;
    int szamjegyekSzama = szamjegyekSzama(N);
    int osszeg = 0;


    while (N>0){
            int szamjegy = N%10;
            osszeg += (int) Math.pow(szamjegy, szamjegyekSzama);
            N/=10;
    }

    return osszeg == eredetiSzam;
    }

    public void armstrongSzamok(int felsotartomany){
        boolean elso = true;
        for (int i = 0; i <= felsotartomany ; i++) {
            if (armstrongSzamE(i)) {
                IO.print(elso ? "." : ", " + i);
                elso = false;
            }
        }
        IO.print(".");
    }
}
