public class Prueba1 {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("ARREGLO ORIGINAL");
        imprimirArreglo(numeros);

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = numeros[i] + 1;
        }

        System.out.println("\nARREGLO INCREMENTADO +1");
        imprimirArreglo(numeros);

        int suma = suma(numeros);
        int maxValor = maxValor(numeros);
        double promValor = promValor(numeros);

        System.out.println("\nSUMA DEL ARREGLO: " + suma);
        System.out.println("VALOR MAYOR DEL ARREGLO: " + maxValor);
        System.out.println("PROMEDIO DEL ARREGLO: " + promValor);

        System.out.println("\nMETODO FINAL");
        boolean nombreCorrecto = metodoFinal(suma, maxValor, promValor, "Francisco Torres");
        System.out.println("¿El nombre es Francisco Torres?: " + nombreCorrecto);

        System.out.println("\nEJEMPLO DE ENCAPSULAMIENTO");
        Persona persona = new Persona();
        persona.setNombre("Ana Lopez");
        persona.setEdad(25);
        System.out.println("Nombre: " + persona.getNombre());
        System.out.println("Edad: " + persona.getEdad());

        System.out.println("\nEJEMPLO DE HERENCIA Y POLIMORFISMO");
        Empleado empleadoGeneral = new Empleado();
        Empleado desarrollador = new Desarrollador();
        empleadoGeneral.mostrarRol();
        desarrollador.mostrarRol();
    }

    public static void imprimirArreglo(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("Posición " + i + ": " + arreglo[i]);
        }
    }

    public static int suma(int[] arreglo) {
        int total = 0;

        for (int i = 0; i < arreglo.length; i++) {
            total = total + arreglo[i];
        }

        return total;
    }

    public static int maxValor(int[] arreglo) {
        int mayor = arreglo[0];

        for (int i = 1; i < arreglo.length; i++) {
            if (arreglo[i] > mayor) {
                mayor = arreglo[i];
            }
        }

        return mayor;
    }

    public static double promValor(int[] arreglo) {
        int total = suma(arreglo);
        return (double) total / arreglo.length;
    }

    public static boolean metodoFinal(int suma, int maxValor, double promValor, String nombre) {
        int resta = suma - maxValor;
        double multiplicacion = suma * maxValor * promValor;

        System.out.println("Resta (suma - maxValor): " + resta);
        System.out.println("Multiplicación (suma * maxValor * promValor): " + multiplicacion);

        return nombre.equals("Francisco Torres");
    }
}
