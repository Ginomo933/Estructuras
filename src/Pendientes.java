import java.util.HashMap;
import java.util.Map;

public class Pendientes {
    static void main() {
        int[] pendientes = {1, 2, 1, 1, 2, 3, 2, 5, 7, 5, 11, 1};
        System.out.println(parejasDePendientes(pendientes));
    }
    public static int parejasDePendientes(int[] pendientes) {
        Map<Integer, Integer> mapa = new HashMap<>();
        int contador = 0;

        for (int i = 0; i < pendientes.length; i++){
            mapa.put(pendientes[i], mapa.getOrDefault(pendientes[i], 0) + 1);
        }

        for (Integer value : mapa.values()) {
                contador += value / 2;

        }
        return contador;

    }
}
