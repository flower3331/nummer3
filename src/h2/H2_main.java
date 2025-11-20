package h2;

public class H2_main {
     static void main(String[] args) {
        int jahr = 2000;
        boolean schalt = true ;

        if ((jahr % 400 == 0) || ((jahr % 4==0) && jahr % 100 != 0)) {
            schalt = true;
            System.out.println(jahr + " ist ein Schaltjahr!");
        }
        else {
            schalt = false;
            System.out.println(jahr + " ist kein Schaltjahr");
        }
     }
}
