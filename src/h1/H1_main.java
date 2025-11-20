package h1;

public class H1_main {
    static void main(String[] args) {

        int rating = -2;
        double guthaben = -100;
        double monEingang = 200;

        boolean warnhinweis = false;
        boolean negativ = false;


        if (guthaben < 0 && Math.abs(monEingang) >= Math.abs(guthaben)) {
            negativ = true;
            rating = rating + 1;
        } else if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating > 0) {
            negativ = true;
            rating = rating - 1;
            warnhinweis = false;
        } else if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
            negativ = true;
            rating = rating - 1;
            warnhinweis = true;
        } else if (guthaben > 0) {
            rating = rating + 3;
        } else if (Math.abs(guthaben) == 0) {
            rating = rating + 2;
        }
        else {
            warnhinweis = false;
            negativ = false;
        }


        System.out.println("rating is " + rating);
        if (warnhinweis == true) {
            System.out.println("warnhinweis: negative rating");
        }
        if (negativ == true) {
            System.out.println("negatives Guthaben");
        }
    }
}



