import java.io.*;
import java.util.*;

public class CountCountries {
    public static void main(String[] args) throws IOException {
        System.out.println(countCountries().getOrDefault("España", 0));
    }
    public static Map<String,Integer> countCountries() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("resources/Colfuturo-Seleccionados.csv"));
        String line;
        String pais;
        String [] datos;
        Map<String, Integer> paises = new HashMap<>();
        reader.readLine();

        while ((line = reader.readLine())!=null) {
            datos = line.split(",");
            pais = datos[6];
            paises.put(pais,paises.getOrDefault(pais,0)+1);
        }
        reader.close();
        return paises;
    }
}
