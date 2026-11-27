package urna;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.*;
import com.google.firebase.cloud.FirestoreClient;
import com.google.cloud.firestore.*;
import java.util.*;
public class FirestoreRepositorio implements Repositorio {
    private final Firestore db;
    public FirestoreRepositorio() throws Exception {
        FirebaseApp.initializeApp(FirebaseOptions.builder().setCredentials(GoogleCredentials.getApplicationDefault()).build());
        db=FirestoreClient.getFirestore();
    }
    public void salvar(String id,List<Voto> votos) throws Exception {
        // Dois documentos independentes, gravados atomicamente e sem identificação do eleitor.
        WriteBatch batch=db.batch();
        for(Voto v:votos) {
            String chave=UUID.nameUUIDFromBytes((id+v.cargo()).getBytes(java.nio.charset.StandardCharsets.UTF_8)).toString();
            batch.set(db.collection("votos").document(chave),Map.of("cargo",v.cargo(),"numero",v.numero(),"tipo",v.tipo()));
        }
        batch.commit().get();
    }
    public List<Voto> listar() throws Exception {
        List<Voto> votos=new ArrayList<>();
        for(QueryDocumentSnapshot d:db.collection("votos").get().get().getDocuments()) votos.add(new Voto(d.getString("cargo"),d.getString("numero"),d.getString("tipo")));
        return votos;
    }
}
