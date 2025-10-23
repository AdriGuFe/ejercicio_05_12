public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.print("""
                    Este programa muestra los n primeros números de la serie de Fibonacci.
                    Por favor, introduzca n: """ + " ");
            int num = Integer.parseInt(System.console().readLine());
            if (num == 1)
                System.out.print("0");
            else if (num > 1) {
                int ultimo = 1;
                int penultimo = 0;
                System.out.print("0 1 ");
                for (int i = 3; i <= num; i++) {
                    int siguiente = ultimo + penultimo;
                    System.out.print(siguiente + " ");
                    penultimo = ultimo;
                    ultimo = siguiente;
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Error, entrada no válida");
        } catch (Exception e) {
            System.out.println("Error inesperado");
        }
    }
}