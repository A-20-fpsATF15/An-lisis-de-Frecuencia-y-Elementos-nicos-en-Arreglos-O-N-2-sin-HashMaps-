package ejercicio2;

public class Ejercicio2 {
    public static void main(String[] args) {
      int[] arr2={1,2,3,2,1,3};
      analizarNumeros(arr2);
      
    }
    
                public static void analizarNumeros(int[] arr) {
                // Variable para acumular los números únicos
                String unicos = ""; 

                for (int i = 0; i < arr.length; i++) {
                    // 1. Lógica de Salto: si ya marcamos el número, lo ignoramos
                    if (arr[i] == -1) { 
                        continue; 
                    }

                    int numeroActual = arr[i]; 
                    int contador = 0;

                    // 2. Bucle interno (j) para contar y marcar
                    for (int j = i; j < arr.length; j++) {
                        if (arr[j] == numeroActual) {
                            arr[j] = -1; // Marcamos como contado
                            contador++;
                        }
                    }

                    // 3. Impresión y Acumulación
                    System.out.println("El número " + numeroActual + " aparece " + contador + " veces.");

                    if (contador == 1) {
                        // Lógica para el formato con comas
                        if (unicos.isEmpty()) {
                            unicos = String.valueOf(numeroActual);
                        } else {
                            unicos += ", " + numeroActual;
                        }
                    }
                }

                // 4. Impresión Final
                System.out.println("----");
                System.out.println("Números únicos: " + unicos);
                }
}
