import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("¿Cual va a ser el nombre de tu mascota?");
        String nombreMacota = sc.nextLine();

        String aspectoMascota;

        do {
            System.out.println("Elige un aspecto para tu mascota:\n" +
                    "1. 🐶\n" +
                    "2. 🐱\n" +
                    "3. 🐷\n" +
                    "4. 🐹\n");

            aspectoMascota = sc.nextLine();

            switch (aspectoMascota) {
                case "1":
                    aspectoMascota = "🐶";
                    break;
                case "2":
                    aspectoMascota = "🐱";
                    break;
                case "3":
                    aspectoMascota = "🐷";
                    break;
                case "4":
                    aspectoMascota = "🐹";
                    break;
                default:
                    System.out.println("No has elegido un aspecto válido.");
                    break;
            }

        } while (!aspectoMascota.equals("🐶") &&
                !aspectoMascota.equals("🐱") &&
                !aspectoMascota.equals("🐷") &&
                !aspectoMascota.equals("🐹"));

        System.out.println("Tu mascota es " + aspectoMascota + nombreMacota);

        int energia = 5;
        int hambre = 5;
        int felicidad = 5;
        int dinero = 5;
        int comida = 0;
        boolean muerto = false;



        do {

            System.out.println("-----------------------------------------------\n" +
                    "=== " + aspectoMascota + " " + nombreMacota + " " + aspectoMascota + " ===\n" +
                    "Energia: " + energia +
                    " Hambre: " + hambre +
                    " Felicidad: " + felicidad +
                    " Dinero: " + dinero +
                    " Comida: " + comida + "\n" +
                    "-----------------------------------------------");

            System.out.println("¿Que quieres hacer con " + nombreMacota + "?\n" +
                    "1. Jugar\n" +
                    "2. Comer\n" +
                    "3. Dormir\n" +
                    "4. Tienda\n" +
                    "5. Ver estado\n" +
                    "6. Salir");

            String opcion = sc.nextLine();

            switch (opcion) {

                case "1":

                    System.out.println("¿A que quieres jugar?\n" +
                            "1. Dados\n" +
                            "2. Piedra, papel o tijera");

                    String juego = sc.nextLine();

                    switch (juego) {

                        // Dados
                        case "1":

                            int dadoJugador = random.nextInt(6) + 1;
                            int dadoMascota = random.nextInt(6) + 1;

                            System.out.println("Tu dado: " + dadoJugador);
                            System.out.println("Dado de " + nombreMacota + ": " + dadoMascota);

                            if (dadoJugador > dadoMascota) {

                                System.out.println("¡Has ganado!");

                                felicidad += 2;
                                dinero += 3;
                                energia -= 2;

                            } else if (dadoJugador < dadoMascota) {

                                System.out.println("Has perdido...");
                                felicidad -= 1;

                            } else {

                                System.out.println("¡Empate!");

                            }

                            break;

                        case "2":

                            String[] opcionesJuego = {
                                    "Piedra", "Papel", "Tijera"
                            };

                            int eleccionJugador;

                            do {
                                System.out.println("Elige tu jugada:\n" +
                                        "1. Piedra\n" +
                                        "2. Papel\n" +
                                        "3. Tijera");

                                eleccionJugador = Integer.parseInt(sc.nextLine());

                            } while (eleccionJugador < 1 || eleccionJugador > 3);

                            int eleccionMascota = random.nextInt(3);

                            System.out.println("Tu elección: " +
                                    opcionesJuego[eleccionJugador - 1]);

                            System.out.println("Elección de " + nombreMacota + ": " +
                                    opcionesJuego[eleccionMascota]);

                            if (eleccionJugador - 1 == eleccionMascota) {

                                System.out.println("¡Empate!");

                            } else if (
                                    (eleccionJugador == 1 && eleccionMascota == 2) ||
                                            (eleccionJugador == 2 && eleccionMascota == 0) ||
                                            (eleccionJugador == 3 && eleccionMascota == 1)
                            ) {

                                System.out.println("¡Has ganado!");

                                felicidad += 2;
                                dinero += 3;
                                energia -= 2;

                            } else {

                                System.out.println("Has perdido...");
                                felicidad -= 1;

                            }

                            break;

                        default:
                            System.out.println("Juego no válido.");
                            break;
                    }

                    break;

            } while ();
    }
}
