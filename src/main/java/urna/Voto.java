package urna;

public class Voto {
    private final String cargo;
    private final String numero;
    private final String tipo;

    public Voto(String cargo, String numero, String tipo) {
        this.cargo = cargo;
        this.numero = numero;
        this.tipo = tipo;
    }

    public String cargo() { return cargo; }
    public String numero() { return numero; }
    public String tipo() { return tipo; }
}
