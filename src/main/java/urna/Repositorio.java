package urna;
import java.util.*;
public interface Repositorio {
    void salvar(String id,List<Voto> votos) throws Exception;
    List<Voto> listar() throws Exception;
}
