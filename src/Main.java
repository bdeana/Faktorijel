import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner unos = new Scanner(System.in);

        try {
             System.out.println("Unesite broj kojem želite izračunati faktorijel !: ");
             int broj = unos.nextInt();
             System.out.println("Faktorijel broja " + broj + " je " + faktorijel(broj));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    public static int faktorijel(int broj){
        if (broj <= 0) {
            throw new IllegalArgumentException("Broj mora biti veći od 0!");
        } else {
            int prvi = 1;
            for (int i = 1; i <= broj; i++) {
                prvi *= i;
            }
            return prvi;
        }
    }
}
