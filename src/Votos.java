import java.util.*;

public class Votos {
    static void main() {
        List<String> votos = new ArrayList<>(List.of("Ana", "Luis", "Marta","Ivan", "Nerea", "Yhoncalvon", "Luis", "Luis", "Marta","Ana","Luis"));
        System.out.println(ganador(votos));
    }
    public static String ganador(List<String> votos) {
        String normalizado;
        int maxVotos = 0;
        String ganador = "";
        Map<String, Integer> recuentos = new HashMap<>();

        for(String voto : votos) {
            normalizado = voto.trim().toLowerCase();
            recuentos.put(normalizado,recuentos.getOrDefault(normalizado,0)+1);
        }
        for (Map.Entry<String, Integer> entry : recuentos.entrySet()){
            if (entry.getValue() > maxVotos) {
                maxVotos = entry.getValue();
                ganador = entry.getKey().substring(0, 1).toUpperCase() + entry.getKey().substring(1);
            }
        }
        return ganador;
    }
}
