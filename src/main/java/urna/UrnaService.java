package urna;

import java.util.*;

public class UrnaService {
    private final List<Candidato> candidatos = List.of(
        new Vereador("10101", "Alex Silva", "Grupo Aurora"),
        new Vereador("20202", "Lia Costa", "Grupo Horizonte"),
        new Prefeito("10", "Rui Lima", "Grupo Aurora"),
        new Prefeito("20", "Eva Rocha", "Grupo Horizonte")
    );
    private final List<Voto> votos = new ArrayList<>();
    private final Repositorio repositorio;
    private String id = UUID.randomUUID().toString();

    public UrnaService(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    public String cargo() {
        return votos.isEmpty() ? "Vereador" : "Prefeito";
    }

    public int digitos() {
        return votos.isEmpty() ? 5 : 2;
    }

    public boolean fim() {
        return votos.size() == 2;
    }

    public List<Candidato> candidatos() {
        return candidatos;
    }

    public Optional<Candidato> buscar(String numero) {
        for (Candidato candidato : candidatos) {
            if (candidato.cargo().equals(cargo()) && candidato.numero().equals(numero)) {
                return Optional.of(candidato);
            }
        }
        return Optional.empty();
    }

    public void confirmar(String numero, boolean branco) {
        if (fim()) {
            throw new IllegalArgumentException("Votação encerrada");
        }
        if (!branco && (!numero.matches("[0-9]+") || numero.length() != digitos())) {
            throw new IllegalArgumentException("Voto incompleto");
        }
        String tipo;
        if (branco) {
            tipo = "BRANCO";
            numero = "";
        } else if (buscar(numero).isPresent()) {
            tipo = "VALIDO";
        } else {
            tipo = "NULO";
        }
        votos.add(new Voto(cargo(), numero, tipo));
    }

    public void salvar() throws Exception {
        if (!fim()) {
            throw new IllegalStateException("Votação incompleta");
        }
        repositorio.salvar(id, votos);
    }

    public void reiniciar() {
        votos.clear();
        id = UUID.randomUUID().toString();
    }

    public Map<String, Long> apurar() throws Exception {
        Map<String, Long> resultado = new TreeMap<>();
        for (Candidato candidato : candidatos) {
            resultado.put(chave(candidato), 0L);
        }
        for (String cargo : List.of("Vereador", "Prefeito")) {
            resultado.put(cargo + " / BRANCO", 0L);
            resultado.put(cargo + " / NULO", 0L);
        }
        for (Voto voto : repositorio.listar()) {
            String chave = voto.cargo() + " / " + voto.tipo();
            if (voto.tipo().equals("VALIDO")) {
                chave = voto.cargo() + " / " + voto.numero();
                for (Candidato candidato : candidatos) {
                    if (candidato.cargo().equals(voto.cargo()) && candidato.numero().equals(voto.numero())) {
                        chave = chave(candidato);
                        break;
                    }
                }
            }
            resultado.put(chave, resultado.getOrDefault(chave, 0L) + 1);
        }
        return resultado;
    }

    private String chave(Candidato candidato) {
        return candidato.cargo() + " / " + candidato.numero() + " / " + candidato.nome();
    }
}
