import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class ExemploArray {

    public static void main(String[] args) {
//        int[] inteiros = new int[8];
//        inteiros[0] = 10;
//        inteiros[1] = 20;
//        inteiros[2] = 30;
//        inteiros[3] = 10;
//        inteiros[4] = 20;
//        inteiros[5] = 30;
//        inteiros[6] = 10;
//        inteiros[7] = 20;
//
//        for (int i = 0; i < inteiros.length; i++){
//            System.out.println(inteiros[i]);
//        }
//        ArrayList<Integer> inteiros;
//        inteiros = new ArrayList<>();
//        inteiros.add(10);
//        inteiros.add(20);
//        inteiros.add(30);
//        System.out.println(inteiros.get(1));
//        HashSet<Integer> inteiros = new HashSet<Integer>();
//        inteiros.add(10);
//        inteiros.add(20);
//        inteiros.add(30);
//        for (Integer i : inteiros) {
//            System.out.println(i);
//        }
        HashMap<String, Integer> inteiros = new HashMap<String, Integer>();
        inteiros.put("A", 10);
        inteiros.put("B", 20);
//        for (String letra : inteiros.keySet()) {
//            System.out.println(letra);
//        }
//        for (Integer valor : inteiros.values()) {
//            System.out.println(valor);
        for (String letra : inteiros.keySet()) {
            int valor = inteiros.get(letra);
            System.out.println(letra + ": " + valor);
        }
    }
}
