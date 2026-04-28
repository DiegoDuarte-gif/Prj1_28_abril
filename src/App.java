//Diego Ferreira Duarte
// RA: 1261933438
import java.util.Scanner;
public class App {
     public static void imprimirArray(int[] imprimirLista){
        for(int i = 0; i<5; i++){
        System.out.println(imprimirLista[i] + " ");}
        
     } 
     public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite os 5 números inteiros separados com espaço: ");
        int[] lista = new int[5];
        for (int i = 0; i <5; i++){
            lista [i] = scanner.nextInt();
        }
        imprimirArray(lista);
        scanner.close(); 
    }}

