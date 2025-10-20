public class App {
    public static void main(String[] args) throws Exception {
        try {
            int positivos = 0;
            int negativos = 0;
            int i = 0;
            System.out.println("Por favor, introduzca 10 números enteros: ");
            while (i < 10) {
                int num = Integer.parseInt(System.console().readLine());
                if (num < 0) {
                    negativos++;
                } else {
                    positivos++;
                }
                i++;
            }
            System.out.printf("Ha introducido %d positivos y %d negativos.", positivos, negativos);
        } catch (NumberFormatException e) {
            System.out.println("Ha introducido un valor inválido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}
