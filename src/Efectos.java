import java.util.*;
import java.util.stream.*;

/**
 * Efectos.java
 * Métodos estáticos que devuelven Efecto para cada carta (1..14).
 * Usa numero de carta para identificarla.
 */
public class Efectos {

    private static final Scanner sc = new Scanner(System.in);

    public static Efecto oracion() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("ORACIÓN")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return; // No encontrada

            // Verificar cartas adyacentes
            int izquierda = idx -1;
            int derecha = idx + 1;

            List<Integer> opciones = new ArrayList<>();
            if (izquierda >= 1) opciones.add(izquierda);
            if (derecha <= senda.size() - 2) opciones.add(derecha);

            if (opciones.isEmpty()) return;

            // Preguntar al jugador
            System.out.println("ORACIÓN: elige carta adyacente para intercambiar:");
            for (int i = 0; i < opciones.size(); i++) {
                int pos = opciones.get(i);
                System.out.println((i + 1) + ") [" + pos + "] " + senda.get(pos));
            }

            int choice = -1;
            while (choice < 1 || choice > opciones.size()) {
                System.out.print("Selecciona opción: ");
                try {
                    choice = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    choice = -1;
                }
            }

            int objetivo = opciones.get(choice - 1);
            Collections.swap(senda, idx, objetivo);
            System.out.println("ORACIÓN: intercambió con " + senda.get(idx).nombre + ".");

        };
    }       // Fin ORACION

    public static Efecto duda() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("DUDA")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return; // No encontrada

            int izquierda = idx - 1;
            int derecha = idx + 1;

            // Caso: tiene dos adyacentes en medio
            if (izquierda >= 1 && derecha <= senda.size() - 2) {
                Collections.swap(senda, izquierda, derecha);
                System.out.println("DUDA: intercambió las dos cartas adyacentes.");
            }
            // Caso: está pegada al inicio (solo tiene derecha)
            else if (derecha <= senda.size() - 2) {
                Carta c = senda.remove(idx);
                senda.add(idx + 1, c); // mover un espacio a la derecha
                System.out.println("DUDA: se movió un espacio hacia la derecha.");
            }
            // Caso: está pegada al final (solo tiene izquierda)
            else if (izquierda >= 1) {
                Carta c = senda.remove(idx);
                senda.add(idx - 1, c); // mover un espacio a la izquierda
                System.out.println("DUDA: se movió un espacio hacia la izquierda.");
            }
        };
    }       // Fin DUDA


    public static  Efecto rencor(){
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("RENCOR")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return; // No encontrada

            int izquierda = idx - 1;
            int derecha = idx + 1;

            Carta victima = null;

            // Si esta en medio de aprendiz y deidad
            if ((izquierda >= 0 && senda.get(izquierda).tipo.equals("Especial")) ||
                    (derecha < senda.size() && senda.get(derecha).tipo.equals("Especial"))) {
                System.out.println("RENCOR no puede destruir Aprendiz ni Deidad.");
                return;
            }

            // Caso donde hay dos adyacentes
            if (izquierda >= 1 && derecha <= senda.size() - 2) {
                Carta Izq = senda.get(izquierda);
                Carta Der = senda.get(derecha);
                victima = (Izq.numero <= Der.numero) ? Izq : Der;
            }

            // Caso con solo izquierda
            else if (izquierda >= 1) {
                victima = senda.get(izquierda);
            }
            // Caso con solo derecha
            else if (derecha <= senda.size() - 2) {
                victima = senda.get(derecha);
            }

            if (victima != null) {
                senda.remove(victima);
                System.out.println("RENCOR destruyó a " + victima.nombre + " (nivel " + victima.numero + ")");
            }

        };
    }       // Fin RENCOR

    public static Efecto miedo(){
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("MIEDO")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return; // No encontrada

            int izquierda = idx - 1;
            int derecha = idx + 1;

            Carta victima = null;

            // Si esta en medio de aprendiz y deidad
            if ((izquierda >= 0 && senda.get(izquierda).tipo.equals("Especial")) ||
                    (derecha < senda.size() && senda.get(derecha).tipo.equals("Especial"))) {
                System.out.println("MIEDO no puede mover Aprendiz ni Deidad.");
                return;
            }

            // Caso donde hay dos adyacentes
            if (izquierda >= 1 && derecha <= senda.size() - 2) {
                Carta Izq = senda.get(izquierda);
                Carta Der = senda.get(derecha);
                victima = (Izq.numero <= Der.numero) ? Izq : Der;
            }

            // Caso con solo izquierda
            else if (izquierda >= 1) {
                victima = senda.get(izquierda);
            }
            // Caso con solo derecha
            else if (derecha <= senda.size() - 2) {
                victima = senda.get(derecha);
            }

            if (victima != null) {
                senda.remove(victima);
                senda.add(1, victima);
                System.out.println("MIEDO mandó a " + victima.nombre + " (nivel " + victima.numero + ") al inicio de la senda");
            }
        };
    }       // Fin MIEDO

    public static Efecto pereza(){
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("PEREZA")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return; // No encontrada

            int izquierda = idx - 1;
            int derecha = idx + 1;

            Carta victima = null;

            // Caso donde hay dos adyacentes y puede mover una dos espacios a la derecha
            if (izquierda >= 1 && derecha <= senda.size() - 2  && idx >= 4) {
                Carta Izq = senda.get(izquierda);
                Carta Der = senda.get(derecha);
                victima = (Izq.numero <= Der.numero) ? Izq : Der;
            }

            // Caso donde no puede mover y solo avanza
            else if (idx < 4) {
                Carta c = senda.remove(idx);
                senda.add(idx + 1, c); // mover un espacio a la derecha
                System.out.println("PEREZA: se movió un espacio hacia la derecha.");
            }

            if (victima != null) {
                senda.remove(victima);
                senda.add(idx - 2, victima);
                System.out.println("PEREZA mandó a " + victima.nombre + " (nivel " + victima.numero + ") dos espacios hacia atras");
            }
        };
    }       // Fin PEREZA

    public static Efecto ejercicio() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("EJERCICIO")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return; // No encontrada

            // Posibles cartas a mover: hasta 2 espacios de distancia
            int[] posibles = {idx - 2, idx - 1, idx + 1, idx + 2};

            System.out.println("EJERCICIO: puedes mover una carta hasta 2 espacios de distancia.");
            for (int pos : posibles) {
                if (pos >= 1 && pos <= senda.size() - 2) { // dentro de límites
                    Carta c = senda.get(pos);
                    if (!c.tipo.equals("Especial")) {
                        System.out.println("Opción índice " + pos + ": " + c.nombre + " (nivel " + c.numero + ")");
                    }
                }
            }

            System.out.println("Elige el índice de la carta a mover:");
            int indiceVictima = sc.nextInt();

            // Validar elección
            if (indiceVictima < 1 || indiceVictima > senda.size() - 2) {
                System.out.println("EJERCICIO: índice inválido.");
                return;
            }

            Carta victima = senda.get(indiceVictima);
            if (victima.tipo.equals("Especial")) {
                System.out.println("EJERCICIO no puede mover Aprendiz ni Deidad.");
                return;
            }

            System.out.println("Elige nueva posición para " + victima.nombre + ":");
            int nuevaPos = sc.nextInt();

            // Ajustar para no invadir Aprendiz
            nuevaPos = Math.max(1, Math.min(nuevaPos, senda.size() - 1));


            // Mover carta
            senda.remove(victima);
            senda.add(nuevaPos, victima);

            System.out.println("EJERCICIO movió a " + victima.nombre + " (nivel " + victima.numero + ") al índice " + nuevaPos);
        };
    }       // Fin EJERCICIO


    public static Efecto cizanoso(){
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("CIZAÑOSO")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return; // No encontrada

            int izquierda = idx - 1;
            int derecha = idx + 1;

            Carta victima = null;

            // Buscar la carta adyacente de menor nivel
            if (izquierda >= 1 && derecha <= senda.size() - 2) {
                Carta cIzq = senda.get(izquierda);
                Carta cDer = senda.get(derecha);
                victima = (cIzq.numero <= cDer.numero) ? cIzq : cDer;
            } else if (izquierda >= 1) {
                victima = senda.get(izquierda);
            } else if (derecha <= senda.size() - 2) {
                victima = senda.get(derecha);
            }

            if (victima == null) {
                System.out.println("CIZAÑOSO no encontró carta adyacente válida.");
                return;
            }

            // Caso especial: si la víctima es RENCOR
            if (victima.nombre.equals("RENCOR")) {
                int posRencor = senda.indexOf(victima);
                int nuevaPos = Math.max(1, posRencor - 2); // dos espacios hacia el Aprendiz
                senda.remove(victima);
                senda.add(nuevaPos, victima);
                System.out.println("CIZAÑOSO movió a RENCOR dos espacios hacia el Aprendiz.");
            } else {
                // Mover la víctima un espacio antes de RENCOR
                int posRencor = -1;
                for (int i = 0; i < senda.size(); i++) {
                    if (senda.get(i).nombre.equals("RENCOR")) {
                        posRencor = i;
                        break;
                    }
                }
                if (posRencor == -1) {
                    System.out.println("CIZAÑOSO no encontró a RENCOR en la senda.");
                    return;
                }

                senda.remove(victima);
                int nuevaPos = Math.max(1, posRencor - 1); // justo antes de RENCOR
                senda.add(nuevaPos, victima);
                System.out.println("CIZAÑOSO mandó a " + victima.nombre +
                        " (nivel " + victima.numero + ") un espacio antes de RENCOR.");
            }
        };
    }// Fin CIZAÑOSO

    public static Efecto filosofia() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("FILOSOFÍA")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return; // No encontrada

            // Distancias posibles: 1, 2, 3
            int list[] = {-3, -2, -1, 1, 2, 3};

            System.out.println("FILOSOFÍA: puedes mover una carta entre 1 y 3 espacios de distancia.");
            for (int dist : list) {
                int pos = idx + dist;
                if (pos >= 1 && pos < senda.size()) { // dentro de límites
                    Carta c = senda.get(pos);
                    if (pos != 0) { // nunca mover Aprendiz
                        System.out.println("Carta en índice " + pos + ": " + c.nombre + " (nivel " + c.numero + ")");
                    }
                }
            }

            System.out.println("Elige el índice de la carta a mover:");
            int indiceVictima = sc.nextInt();

            if (indiceVictima < 1 || indiceVictima >= senda.size()) {
                System.out.println("FILOSOFÍA: índice inválido.");
                return;
            }

            Carta victima = senda.get(indiceVictima);
            if (victima.nombre.equals("Aprendiz")) {
                System.out.println("FILOSOFÍA no puede mover al Aprendiz.");
                return;
            }

            System.out.println("Elige dirección (I = izquierda, D = derecha):");
            String direccion = sc.next().trim().toUpperCase();

            System.out.println("Elige cuántos espacios mover (1 a 3):");
            int espacios = sc.nextInt();

            if (espacios < 1 || espacios > 3) {
                System.out.println("FILOSOFÍA: distancia inválida.");
                return;
            }

            int posVictima = senda.indexOf(victima);
            int nuevaPos = posVictima;

            if (direccion.equals("I")) {
                nuevaPos = Math.max(1, posVictima - espacios);
            } else if (direccion.equals("D")) {
                nuevaPos = Math.min(senda.size() - 1, posVictima + espacios);
            } else {
                System.out.println("FILOSOFÍA: dirección inválida.");
                return;
            }

            // Mover carta
            senda.remove(victima);
            senda.add(nuevaPos, victima);

            System.out.println("FILOSOFÍA movió a " + victima.nombre +
                    " (nivel " + victima.numero + ") al índice " + nuevaPos);
        };
    }

    // HERBOLARIA: adelanta una carta adyacente 1 espacio.
// El jugador elige cuál de las adyacentes mover.
    public static Efecto herbolaria() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("HERBOLARIA")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return;

            int[] list = {-1, 1};
            ArrayList<Integer> opciones = new ArrayList<>();
            for (int d : list) {
                int pos = idx + d;
                if (pos >= 1 && pos < senda.size()) opciones.add(pos);
            }

            if (opciones.isEmpty()) {
                System.out.println("HERBOLARIA: no hay cartas válidas.");
                return;
            }

            System.out.println("HERBOLARIA: elige carta adyacente para adelantar 1 espacio:");
            for (int i = 0; i < opciones.size(); i++) {
                int pos = opciones.get(i);
                Carta c = senda.get(pos);
                System.out.println(i + " -> índice " + pos + ": " + c.nombre);
            }

            Scanner sc = new Scanner(System.in);
            int opt = sc.nextInt();
            if (opt < 0 || opt >= opciones.size()) return;

            int posVict = opciones.get(opt);
            if (posVict == 0) {
                System.out.println("HERBOLARIA no puede mover al Aprendiz.");
                return;
            }

            int nuevaPos = Math.min(senda.size() - 1, posVict + 1);
            Carta temp = senda.get(posVict);
            senda.remove(posVict);
            if (posVict < nuevaPos) nuevaPos--;
            senda.add(nuevaPos, temp);

            System.out.println("HERBOLARIA adelantó a " + temp.nombre + " al índice " + nuevaPos);
        };
    }

    // MEDITACIÓN: permite al jugador elegir una carta cercana (1-2 espacios) y moverla hacia el Aprendiz.
    public static Efecto meditacion() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("MEDITACIÓN")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return;

            int[] list = {-2, -1, 1, 2};
            ArrayList<Integer> opciones = new ArrayList<>();
            for (int d : list) {
                int pos = idx + d;
                if (pos >= 1 && pos < senda.size()) opciones.add(pos);
            }

            if (opciones.isEmpty()) {
                System.out.println("MEDITACIÓN: no hay cartas válidas.");
                return;
            }

            System.out.println("MEDITACIÓN: elige carta para acercar al Aprendiz:");
            for (int i = 0; i < opciones.size(); i++) {
                int pos = opciones.get(i);
                Carta c = senda.get(pos);
                System.out.println(i + " -> índice " + pos + ": " + c.nombre);
            }

            Scanner sc = new Scanner(System.in);
            int opt = sc.nextInt();
            if (opt < 0 || opt >= opciones.size()) return;

            int posVict = opciones.get(opt);
            if (posVict == 0) {
                System.out.println("MEDITACIÓN no puede mover al Aprendiz.");
                return;
            }

            int nuevaPos = Math.max(1, posVict - 1);
            Carta temp = senda.get(posVict);
            senda.remove(posVict);
            if (posVict < nuevaPos) nuevaPos--;
            senda.add(nuevaPos, temp);

            System.out.println("MEDITACIÓN movió a " + temp.nombre + " hacia el Aprendiz (índice " + nuevaPos + ")");
        };
    }

    // ENVIDIA: mueve la carta adyacente de mayor nivel al lado de FILOSOFÍA (si existe).
    public static Efecto envidia() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("ENVIDIA")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return;

            int izq = idx - 1;
            int der = idx + 1;
            Carta victima = null;

            if (izq >= 1 && der <= senda.size() - 1) {
                Carta cIzq = senda.get(izq);
                Carta cDer = senda.get(der);
                victima = (cIzq.numero >= cDer.numero) ? cIzq : cDer;
            } else if (izq >= 1) {
                victima = senda.get(izq);
            } else if (der <= senda.size() - 1) {
                victima = senda.get(der);
            }

            if (victima == null) {
                System.out.println("ENVIDIA: no hay carta válida.");
                return;
            }

            int posVict = senda.indexOf(victima);
            if (posVict == 0) {
                System.out.println("ENVIDIA no puede mover al Aprendiz.");
                return;
            }

            // Mover justo al lado de ENVIDIA (a la derecha)
            Carta temp = senda.get(posVict);
            senda.remove(posVict);
            int nuevaPos = idx + 1;
            if (posVict < nuevaPos) nuevaPos--;
            senda.add(nuevaPos, temp);

            System.out.println("ENVIDIA colocó a " + temp.nombre + " junto a ENVIDIA en índice " + nuevaPos);
        };
    }

    // PEREGRINO: permite al jugador mover una carta cercana (1-3 espacios) hacia cualquier posición elegida.
    public static Efecto peregrino() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("PEREGRINO")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return;

            int[] list = {-3, -2, -1, 1, 2, 3};
            ArrayList<Integer> opciones = new ArrayList<>();
            for (int d : list) {
                int pos = idx + d;
                if (pos >= 1 && pos < senda.size()) opciones.add(pos);
            }

            if (opciones.isEmpty()) {
                System.out.println("PEREGRINO: no hay cartas válidas.");
                return;
            }

            System.out.println("PEREGRINO: elige carta para mover:");
            for (int i = 0; i < opciones.size(); i++) {
                int pos = opciones.get(i);
                Carta c = senda.get(pos);
                System.out.println(i + " -> índice " + pos + ": " + c.nombre);
            }

            Scanner sc = new Scanner(System.in);
            int opt = sc.nextInt();
            if (opt < 0 || opt >= opciones.size()) return;

            int posVict = opciones.get(opt);
            if (posVict == 0) {
                System.out.println("PEREGRINO no puede mover al Aprendiz.");
                return;
            }

            System.out.print("Elige nueva posición (1 a " + (senda.size() - 1) + "): ");
            int nuevaPos = sc.nextInt();
            nuevaPos = Math.max(1, Math.min(nuevaPos, senda.size() - 1));

            Carta temp = senda.get(posVict);
            senda.remove(posVict);
            if (posVict < nuevaPos) nuevaPos--;
            senda.add(nuevaPos, temp);

            System.out.println("PEREGRINO movió a " + temp.nombre + " al índice " + nuevaPos);
        };
    }

    public static Efecto magia() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("MAGIA")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return;

            int izq = idx - 1;
            int der = idx + 1;

            // Validar que existan dos cartas adyacentes
            if (izq < 1 || der >= senda.size()) {
                System.out.println("MAGIA: no hay suficientes cartas para intercambiar.");
                return;
            }

            Carta cIzq = senda.get(izq);
            Carta cDer = senda.get(der);

            // Proteger Aprendiz
            if (izq == 0 || der == 0) {
                System.out.println("MAGIA no puede mover al Aprendiz.");
                return;
            }

            // Intercambiar posiciones
            senda.set(izq, cDer);
            senda.set(der, cIzq);

            System.out.println("MAGIA intercambió " + cIzq.nombre + " con " + cDer.nombre + ".");
        };
    }

    public static Efecto cuerpoAstral() {
        return (senda) -> {
            int idx = -1;
            for (int i = 0; i < senda.size(); i++) {
                if (senda.get(i).nombre.equals("CUERPO ASTRAL")) {
                    idx = i;
                    break;
                }
            }
            if (idx == -1) return;

            int[] list = {-3, -2, -1, 1, 2, 3};
            ArrayList<Integer> opciones = new ArrayList<>();
            for (int d : list) {
                int pos = idx + d;
                if (pos >= 1 && pos < senda.size()) { // nunca incluir Aprendiz
                    opciones.add(pos);
                }
            }

            if (opciones.isEmpty()) {
                System.out.println("CUERPO ASTRAL: no hay cartas válidas.");
                return;
            }

            System.out.println("CUERPO ASTRAL: elige carta para mover:");
            for (int i = 0; i < opciones.size(); i++) {
                int pos = opciones.get(i);
                Carta c = senda.get(pos);
                System.out.println(i + " -> índice " + pos + ": " + c.nombre + " (nivel " + c.numero + ")");
            }

            int opt = sc.nextInt();
            if (opt < 0 || opt >= opciones.size()) return;

            int posVict = opciones.get(opt);
            if (posVict == 0) {
                System.out.println("CUERPO ASTRAL no puede mover al Aprendiz.");
                return;
            }

            Carta victima = senda.get(posVict);

            System.out.print("Mover hacia (A = Aprendiz, D = Deidad): ");
            String dir = sc.next().trim().toUpperCase();

            int nuevaPos;
            if (dir.equals("A")) {
                nuevaPos = 1; // justo después del Aprendiz
            } else if (dir.equals("D")) {
                nuevaPos = senda.size() - 1; // posición de Deidad
            } else {
                System.out.println("CUERPO ASTRAL: dirección inválida.");
                return;
            }

            Carta temp = senda.get(posVict);
            senda.remove(posVict);
            if (posVict < nuevaPos) nuevaPos--;
            senda.add(nuevaPos, temp);

            System.out.println("CUERPO ASTRAL movió a " + temp.nombre + " hacia " + (dir.equals("A") ? "el Aprendiz" : "la Deidad") + " (índice " + nuevaPos + ").");
        };
    }


}   // Fin clase