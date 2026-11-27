package urna;

import java.util.*;

public class Memoria implements Repositorio {
    private final Map<String, List<Voto>> dados = new LinkedHashMap<>();

    public synchronized void salvar(String id, List<Voto> votos) {
        dados.put(id, new ArrayList<>(votos));
    }

    public synchronized List<Voto> listar() {
        List<Voto> votos = new ArrayList<>();
        for (List<Voto> lista : dados.values()) {
            votos.addAll(lista);
        }
        return votos;
    }
}
