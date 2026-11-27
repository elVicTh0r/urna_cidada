package urna;
import javax.swing.*;
import java.awt.*;
public class UrnaView extends JFrame {
    private final UrnaService s;
    private String numero="";
    private boolean branco=false,ocupado=false,salvo=false;
    private final JLabel cargo=new JLabel(), digitos=new JLabel(), info=new JLabel();
    private final JButton confirmar=new JButton("CONFIRMA"), novo=new JButton("Novo eleitor"), resultados=new JButton("Apuração");
    public UrnaView(UrnaService s,String modo) {
        super("Urna Cidadã | "+modo);
        this.s=s;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(850,480);
        setLocationRelativeTo(null);
        JPanel root=new JPanel(new BorderLayout(16,16));
        root.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        setContentPane(root);
        JPanel tela=new JPanel(new GridLayout(4,1));
        tela.setBackground(Color.WHITE);
        tela.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        cargo.setFont(new Font("SansSerif",1,26));
        digitos.setFont(new Font("Monospaced",1,36));
        tela.add(cargo);
        tela.add(digitos);
        tela.add(info);
        JLabel aviso=new JLabel("Simulação educativa • candidatos fictícios");
        tela.add(aviso);
        root.add(tela,BorderLayout.CENTER);
        JPanel teclado=new JPanel(new GridLayout(5,3,6,6));
        for(int i=1;i<=9;i++)teclado.add(tecla(i));
        teclado.add(new JLabel());
        teclado.add(tecla(0));
        teclado.add(new JLabel());
        JButton b=new JButton("BRANCO"),c=new JButton("CORRIGE");
        b.setBackground(Color.WHITE);
        c.setBackground(Color.ORANGE);
        confirmar.setBackground(new Color(80,190,110));
        teclado.add(b);
        teclado.add(c);
        teclado.add(confirmar);
        root.add(teclado,BorderLayout.EAST);
        JPanel rodape=new JPanel();
        JButton lista=new JButton("Candidatos");
        rodape.add(lista);
        rodape.add(novo);
        rodape.add(resultados);
        root.add(rodape,BorderLayout.SOUTH);
        b.addActionListener(e-> {
            if(!s.fim()&&!ocupado) {
                branco=true;
                numero="";
                atualizar();
            }
        }
        );
        c.addActionListener(e-> {
            if(!s.fim()&&!ocupado) {
                branco=false;
                numero="";
                atualizar();
            }
        }
        );
        confirmar.addActionListener(e->confirmar());
        novo.addActionListener(e-> {
            if(salvo&&!ocupado) {
                s.reiniciar();
                salvo=false;
                numero="";
                branco=false;
                atualizar();
            }
        }
        );
        lista.addActionListener(e-> {
            StringBuilder t=new StringBuilder();
            for(Candidato x:s.candidatos())t.append(x.cargo()+" — "+x.numero()+" — "+x.nome()+" — "+x.partido()+"\n");
            JOptionPane.showMessageDialog(this,t.toString());
        }
        );
        resultados.addActionListener(e->apurar());
        atualizar();
    }
    private JButton tecla(int n) {
        JButton b=new JButton(""+n);
        b.setFont(new Font("SansSerif",1,22));
        b.setBackground(Color.DARK_GRAY);
        b.setForeground(Color.WHITE);
        b.addActionListener(e-> {
            if(!ocupado&&!s.fim()&&!branco&&numero.length()<s.digitos()) {
                numero+=n;
                atualizar();
            }
        }
        );
        return b;
    }
    private void atualizar() {
        novo.setEnabled(salvo&&!ocupado);
        resultados.setEnabled(!ocupado);
        confirmar.setEnabled(!ocupado&&(!s.fim()||!salvo));
        if(s.fim()) {
            cargo.setText(salvo?"FIM":"Votação concluída");
            digitos.setText(ocupado?"Salvando...":salvo?"Obrigado!":"Confirme para salvar");
            info.setText(salvo?"Votos registrados":"Aguardando registro");
            return;
        }
        cargo.setText("Seu voto para: "+s.cargo());
        digitos.setText(branco?"BRANCO":numero+"_".repeat(s.digitos()-numero.length()));
        info.setText(branco?"Voto em branco":numero.length()==s.digitos()?s.buscar(numero).map(c->c.nome()+" — "+c.partido()).orElse("VOTO NULO"):"Digite o número do candidato");
    }
    private void confirmar() {
        if(ocupado||salvo)return;
        try {
            if(!s.fim()) {
                s.confirmar(numero,branco);
                numero="";
                branco=false;
            }
            if(s.fim()) {
                ocupado=true;
                atualizar();
                new SwingWorker<Void,Void>() {
                    protected Void doInBackground()throws Exception {
                        s.salvar();
                        return null;
                    }
                    protected void done() {
                        ocupado=false;
                        try {
                            get();
                            salvo=true;
                        }
                        catch(Exception ex) {
                            JOptionPane.showMessageDialog(UrnaView.this,"Falha ao salvar. Confirme para tentar novamente.");
                        }
                        atualizar();
                    }
                }
                .execute();
            }
            else atualizar();
        }
        catch(IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,ex.getMessage());
        }
    }
    private void apurar() {
        ocupado=true;
        atualizar();
        new SwingWorker<String,Void>() {
            protected String doInBackground()throws Exception {
                return s.apurar().toString().replace(", ","\n").replace("{","").replace("}","");
            }
            protected void done() {
                ocupado=false;
                atualizar();
                try {
                    JOptionPane.showMessageDialog(UrnaView.this,get(),"Apuração",JOptionPane.INFORMATION_MESSAGE);
                }
                catch(Exception e) {
                    JOptionPane.showMessageDialog(UrnaView.this,"Falha na consulta");
                }
            }
        }
        .execute();
    }
}
