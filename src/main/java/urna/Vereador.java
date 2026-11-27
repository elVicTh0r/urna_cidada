package urna;
public final class Vereador extends Candidato {
    public Vereador(String numero,String nome,String partido) {
        super(numero,nome,partido);
    }
    @Override public String cargo() {
        return "Vereador";
    }
}
