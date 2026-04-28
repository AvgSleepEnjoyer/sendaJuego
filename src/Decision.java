import java.util.*;

public class Decision {
    private static final Scanner sc = new Scanner(System.in);

    // Muestra opciones (índices de la senda) y devuelve el índice elegido (índice en la senda)
    public static int chooseIndexFromList(List<Carta> senda, List<Integer> opciones, String prompt) {
        if (opciones == null || opciones.isEmpty()) return -1;
        System.out.println(prompt);
        for (int i = 0; i < opciones.size(); i++) {
            int idx = opciones.get(i);
            System.out.printf("%d) [%d] %s%n", i + 1, idx, senda.get(idx));
        }
        int choice = -1;
        while (choice < 1 || choice > opciones.size()) {
            System.out.print("Elige opción (número): ");
            String line = sc.nextLine();
            try {
                choice = Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                choice = -1;
            }
        }
        return opciones.get(choice - 1);
    }

    // Pregunta sí/no, devuelve true si sí
    public static boolean askYesNo(String prompt) {
        System.out.print(prompt + " (s/n): ");
        while (true) {
            String line = sc.nextLine().trim().toLowerCase();
            if (line.equals("s") || line.equals("si")) return true;
            if (line.equals("n") || line.equals("no")) return false;
            System.out.print("Responde s o n: ");
        }
    }
}
