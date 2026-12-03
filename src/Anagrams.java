import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Anagrams {
    public static void main(String[] args) throws IOException {
        System.out.println(anagrams(2));
    }

    public static String anagrams(int minGroupSize) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("resources/anagrama.txt"));
        String anagrama;
        String palabra;
        String res = "";

        Map<String, ArrayList<String>> anagramas = new HashMap<>();
        while ((palabra = reader.readLine()) != null){
            anagrama = alphabetize(palabra);
            ArrayList<String> l = anagramas.getOrDefault(anagrama, new ArrayList<>());
            l.add(palabra);
            anagramas.put(anagrama, l);
        }
        reader.close();
        for (List<String> l : anagramas.values()){
            if (l.size() >= minGroupSize){
                res += l.size() + ": " + l.toString() + "\n";
            }
        }
        return res;
    }
    private static String alphabetize(String s) {
        char[] a = s.toCharArray();
        Arrays.sort(a);
        return new String(a);
    }
}
