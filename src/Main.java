import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("¿Cual va a ser el nombre de tu mascota?");
        String nombreMacota = sc.nextLine();

        System.out.println("Elije un aspecto para tu mascota:\n" +
                    "1. 🐶\n" +
                    "2. 🐱\n" +
                    "3. 🐷\n" +
                    "4. 🐹\n");
        String aspectoMascota = sc.nextLine();
        switch (aspectoMascota) {
            case "1":
                aspectoMascota = "🐶";
                System.out.println("tu mascota es " + aspectoMascota + nombreMacota);
                break;
            case "2":
                aspectoMascota = "🐱";
                System.out.println("tu mascota es " + aspectoMascota + nombreMacota);
                break;
            case "3":
                aspectoMascota = "🐷";
                System.out.println("tu mascota es " + aspectoMascota + nombreMacota);
                break;
            case "4":
                aspectoMascota = "🐹";
                System.out.println("tu mascota es " + aspectoMascota + nombreMacota);
                break;
            default:
                System.out.println("no has elejido un aspecto");
                break;
        }
    }
}
