package ejercicios;

import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        int opcion = 0;
        String pantalla = "1. Suma de elementos\n2. Número mayor.\n3. Contar elementos pares\n4. Invertir un arreglo\n5. Eliminar duplicados\n6. Salir\n";
        do{
            try{
                opcion = Integer.parseInt(JOptionPane.showInputDialog(pantalla + "Ingrese una opcion:"));

                switch(opcion){
                    case 1:
                        JOptionPane.showMessageDialog(null, "SUMA DEL ARREGLO [5, 10, 15, 20]", "SUMA DE ELEMENTOS", JOptionPane.INFORMATION_MESSAGE);
                        int[] numeros = {5, 10, 15, 20};
                        int suma = 0;
                        for(int i = 0; i < numeros.length; i++){
                            suma += numeros[i];
                        }
                        JOptionPane.showMessageDialog(null, suma, "TOTAL DE SUMA", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    case 2:
                        JOptionPane.showMessageDialog(null, "VALOR MAYOR DENTRO DEL ARREGLO [40, 32, 41, 10, 15, 90]", "ELEMENTOS", JOptionPane.INFORMATION_MESSAGE);
                        int[] nums = {40, 32, 41, 10, 15, 90};
                        int mayor = nums[0];
                        for(int i = 0; i < nums.length; i++){
                            if(mayor < nums[i]){
                                mayor =  nums[i];
                            }
                        }
                        JOptionPane.showMessageDialog(null, mayor, "ELEMENTO MAYOR.", JOptionPane.INFORMATION_MESSAGE);
                        break;

                    case 3:
                        JOptionPane.showMessageDialog(null, "ARREGLO = [10, 11, 12, 13, 14, 15, 16, 17, 18]", "CANTIDAD DE NÚMEROS PARES DENTRO DE UN ARREGLO", JOptionPane.INFORMATION_MESSAGE);
                        int[] arreglo = {10, 11, 12, 13, 14, 15, 16, 17, 18};
                        int contador = 0;
                        for(int i = 0; i < arreglo.length; i++){
                            if(arreglo[i] % 2 == 0){
                                contador++;
                            }
                        }
                        JOptionPane.showMessageDialog(null, "Cantidad de números pares: "+contador, "CANTIDAD DE NÚMEROS PARES DENTRO DEL ARREGLO",  JOptionPane.INFORMATION_MESSAGE);
                        break;

                    case 4:
                        JOptionPane.showMessageDialog(null, "Invertir el arreglo = [1, 2, 3, 4, 5]", "INVERTIR ARREGLOS", JOptionPane.INFORMATION_MESSAGE);
                        int[] arreglo_nums =  {1, 2, 3, 4, 5};
                        int incio = 0;
                        int fin = arreglo_nums.length - 1;

                        while(incio < fin){
                            int temporal =  arreglo_nums[incio];

                            arreglo_nums[incio] = arreglo_nums[fin];
                            arreglo_nums[fin] = temporal;
                            incio++;
                            fin--;
                        }
                        String resultado = "Arreglo original: [1, 2, 3, 4, 5]\nArreglo invertido:";
                        for(int i = 0; i < arreglo_nums.length; i++){
                            resultado += arreglo_nums[i] + " ";
                        }
                        JOptionPane.showMessageDialog(null, resultado, "INVERTIR ARREGLO", JOptionPane.INFORMATION_MESSAGE);
                        break;

                    case 5:
                        JOptionPane.showMessageDialog(null, "ARREGLO ORIGINAL: [0, 20, 10, 30, 20]", "ELIMINAR DUPLICADO DE ARREGLOS", JOptionPane.INFORMATION_MESSAGE);
                        int[] original = {0, 20, 10, 30, 20};
                        java.util.Arrays.sort(original);

                        int[] temporal = new int[original.length];
                        int j = 0;

                        for(int i = 0; i < original.length-1; i++){
                            if(original[i] != original[i+1]){
                                temporal[j++] = original[i];
                            }
                        }

                        temporal[j++] = original[original.length-1];


                        int[] sin_duplicados = new int[j];
                        for(int k = 0; k < j; k++){
                            sin_duplicados[k] = temporal[k];
                        }
                        String res = "Original ordenado: [0, 10, 20, 20, 30]\nSin duplicados: ";
                        for(int n  = 0; n < sin_duplicados.length; n++){
                            res += sin_duplicados[n] + " ";
                        }
                        JOptionPane.showMessageDialog(null, res, "ARREGLO LUEGO DE ELIMINAR DUPLICADOS",  JOptionPane.INFORMATION_MESSAGE);
                        break;

                }
            }
            catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Por favor ingrese una opcion númerica valida.");
            }

        }while(opcion != 6);
    }
}
