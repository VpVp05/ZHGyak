package ZHGyakorlas;

import java.util.Scanner;

public class MainZH {
    static void main(){
        Scanner scanner = new Scanner(System.in);
        /* 1.Feladat */

        IO.print("Adja meg a másodfokú egyenlet eggyüthatóit (szóközzel elválasztva): ");
        String bemenet =  scanner.nextLine();
        String[] bemenetTömb = bemenet.split("  ");
        double a = Double.parseDouble(bemenetTömb[0]);
        double b = Double.parseDouble(bemenetTömb[1]);
        double c = Double.parseDouble(bemenetTömb[2]);
        Masodfokuegyenlet masodfokuEgyenlet = new Masodfokuegyenlet(a,b,c);
        IO.println("SZAR");
        /* 2.Feladat */
        IO.print("Adja meg a hőmérsékletet adatok tárolására a tömb méretét: ");
        int hőmérsékletTömbMéret = scanner.nextInt();
        Homerseklet homerseklet = new Homerseklet(hőmérsékletTömbMéret);
        IO.println("Generált hőmérsékleti adatok:");
        homerseklet.tombFeltoltes();
        System.out.printf("Az átlaghőmérséklet alatti értékek:");

        int[] atlagAlattiTomb = homerseklet.atlagalattiTomb();


        /*3.Feladat*/
        Armstrongszamok armstrongSzamok = new Armstrongszamok();
        IO.print("Az Armstrong-szám meghatározása adjon meg egy természetes számot: ");
        int szam = scanner.nextInt();
        IO.print(szam + "Armstrong-szám? Válasz: " + (armstrongSzamok.armstrongSzamE(szam)? "Igen" : "Nem"));
        IO.print("Adja meg egy felsőtartományt Armstrong-számok meghatározására: ");
        int tartomány = scanner.nextInt();
        IO.println("Armstrong-számok" + tartomány + "-ig");
        armstrongSzamok.armstrongSzamok(tartomány);


        scanner.close();
    }
}
