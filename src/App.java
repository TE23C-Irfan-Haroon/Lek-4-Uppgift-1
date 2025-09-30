import java.util.Scanner;


public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ange namn: ");
        String namn = sc.nextLine();

        System.out.print("Ange personnummer: ");
        String personnummer = sc.nextLine();

        System.out.print("Ange email: ");
        String email = sc.nextLine();

        System.out.print("Ange mobilnummer: ");
        String mobilnummer = sc.nextLine();

        System.out.print("Ange klass: ");
        String klass = sc.nextLine();

        System.out.print("Ange program: ");
        String program = sc.nextLine();

        Elev nyElev = new Elev(namn, personnummer, email, mobilnummer, klass, program);

        System.out.println("\n--- Registrerad Elev ---");
        nyElev.skrivUtInfo();
        
        sc.nextLine();
    
        sc.close();
    }
}