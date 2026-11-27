package urna;
import javax.swing.*;
public class Main {
    public static void main(String[] args)throws Exception {
        boolean nuvem=java.util.Arrays.asList(args).contains("--firebase");
        Repositorio r=nuvem?new FirestoreRepositorio():new Memoria();
        SwingUtilities.invokeLater(()->new UrnaView(new UrnaService(r),nuvem?"Firestore":"Demonstração local (volátil)").setVisible(true));
    }
}
