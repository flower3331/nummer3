package h3;

public class H3_main {
    static void main(String[] args) {
        int max = 5;
        int fix = 2;
        int wartend = 2;
        boolean istVoll = false;

        while (fix < max && wartend > 0) {
            fix = fix + 1;
            wartend = wartend - 1;
            if (fix == max) {
                istVoll = true;
            }
            else {
                istVoll = false;
            }
        }
        System.out.println("Fixplätze: " + fix + " Wartend: " + wartend);
        if (istVoll == true) {
            System.out.println("voll!");
        }
        else {
            System.out.println("freie Plätze vorhanden");
        }

    }
}

