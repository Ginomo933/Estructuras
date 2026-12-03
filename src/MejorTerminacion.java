import java.util.HashMap;
import java.util.Map;

public class MejorTerminacion {

    public static Map<Character, Integer> terminaciones(String[] boletos) {

        Map<Character, Integer> resultado = new HashMap<>();

        for (int i = 0; i < boletos.length; i++) {
            char ultimo = boletos[i].charAt(boletos[i].length() - 1);

            if (resultado.containsKey(ultimo)) {
                resultado.put(ultimo, resultado.get(ultimo) + 1);
            } else {
                resultado.put(ultimo, 1);
            }
        }

        return resultado;
    }
}