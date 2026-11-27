package urna;
public final class Prefeito extends Candidato {
    public Prefeito(String numero,String nome,String partido) {
        super(numero,nome,partido);
    }
    @Override public String cargo() {
        return "Prefeito";
    }
}
