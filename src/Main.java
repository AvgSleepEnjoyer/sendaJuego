import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Carta> senda = new ArrayList<>();

        // Inicio y fin
        senda.add(new Aprendiz());

        // Los 14 Maestros y Falsos (sin efectos todavía)
        senda.add(new MaestroMalo("DUDA", 1, Efectos.duda()));
        senda.add(new MaestroMalo("RENCOR", 2, Efectos.rencor()));
        senda.add(new MaestroMalo("MIEDO", 3, Efectos.miedo()));
        senda.add(new MaestroMalo("PEREZA", 4, Efectos.pereza()));
        senda.add(new Maestro("EJERCICIO", 5, Efectos.ejercicio()));
        senda.add(new MaestroMalo("CIZAÑOSO", 6, Efectos.cizanoso()));
        senda.add(new Maestro("FILOSOFÍA", 7, Efectos.filosofia()));
        senda.add(new Maestro("HERBOLARIA", 8, Efectos.herbolaria()));
        senda.add(new Maestro("MEDITACIÓN", 9, Efectos.meditacion()));
        senda.add(new Maestro("ORACIÓN", 10, Efectos.oracion()));
        senda.add(new MaestroMalo("ENVIDIA", 11, Efectos.envidia()));
        senda.add(new Maestro("PEREGRINO", 12, Efectos.peregrino()));
        senda.add(new Maestro("MAGIA", 13, Efectos.magia()));
        senda.add(new Maestro("CUERPO ASTRAL", 14, Efectos.cuerpoAstral()));

        senda.add(new Deidad());

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        // Menu
        while (continuar) {

            if (juegoTerminado(senda)) {
                System.out.println("¡Has ganado! Aprendiz y Deidad están juntos.");
            } else {
                System.out.println("El juego continúa...");
            }

            System.out.println("\nOpciones:");
            System.out.println("1) Mostrar senda");
            System.out.println("2) Activar una carta por índice");
            System.out.println("3) Salir");
            System.out.print("Elige opción: ");
            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1":
                    mostrarSenda(senda);
                    break;
                case "2":
                    mostrarSenda(senda);
                    System.out.print("Introduce índice de carta a activar (1.." + (senda.size()-2) + "): ");
                    try {
                        int idx = Integer.parseInt(sc.nextLine().trim());
                        if (idx >= 1 && idx <= senda.size()-2) {
                            Carta c = senda.get(idx);
                            System.out.println("Has elegido: " + c);
                            if (c instanceof Efecto) {
                                ((Efecto) c).activar(senda);
                                mostrarSenda(senda);
                            }
                            // Aquí más adelante pondremos c.activar(senda) cuando tenga efecto
                        } else {
                            System.out.println("Índice fuera de rango.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida.");
                    }
                    break;
                case "3":
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }

        System.out.println("Fin del juego.");
    }

    static void mostrarSenda(List<Carta> senda) {
        System.out.println("Senda:");
        for (int i = 0; i < senda.size(); i++) {
            System.out.print("[" + i + "] " + senda.get(i) + "  ");
        }
        System.out.println();
    }

    public static boolean juegoTerminado(List<Carta> senda){
        // Aprendiz siempre está en índice 0
        int posAprendiz = 0;

        // Buscar la posición de Deidad
        int posDeidad = -1;
        for (int i = 0; i < senda.size(); i++) {
            if (senda.get(i).nombre.equals("DEIDAD")) {
                posDeidad = i;
                break;
            }
        }

        if (posDeidad == -1) return false; // no encontrada

        // Condición de victoria: Aprendiz y Deidad adyacentes
        if (Math.abs(posDeidad - posAprendiz) == 1) {
            return true;
        }

        return false;
    }


}

