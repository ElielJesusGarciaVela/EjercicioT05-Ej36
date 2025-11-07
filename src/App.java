public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        long numero = 0;
        while (!correcto) {
            try {
                numero = Long.parseLong(System.console().readLine("Por favor, introduzca un número entero positivo: "));
                correcto = true;
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número valido.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        long aux = numero * 10 + 1;
        long volteado = 0;
        int contador = 0;
        while (aux > 0) {
            volteado = (volteado * 10) + (aux % 10);
            aux /= 10;
            contador++;
        }
        int resta = 1;
        for (int i = 0; i < contador - 1; i++) {
            resta *= 10;
        }
        if ((volteado - resta) == numero) {
            System.out.println("El " + numero + " es capícua");
        } else {
            System.out.println("El " + numero + " no es capícua");
        }

    }
}
