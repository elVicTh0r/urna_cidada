package urna;
public abstract class Candidato {
    private final String numero, nome, partido;
    protected Candidato(String numero,String nome,String partido) {
        this.numero=numero;
        this.nome=nome;
        this.partido=partido;
    }
    public String numero() {
        return numero;
    }
    public String nome() {
        return nome;
    }
    public String partido() {
        return partido;
    }
    public abstract String cargo();
}
