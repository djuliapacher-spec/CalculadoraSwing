
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CalcForm extends JFrame {

    public CalcForm(){
        setTitle("Calculadoura Swing: 1.0");
        setSize(290, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        initComponents();
    }
   
    private void initComponents(){
        // Painel do Display
        JPanel pnlDisplay = new JPanel();
        pnlDisplay.setBounds(5, 15, 265, 50);
        pnlDisplay.setBackground(new Color(220, 225, 230));
        pnlDisplay.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 150), 1));
        pnlDisplay.setLayout(null);
        add(pnlDisplay);

        // Painel do Botão
        JPanel pnlButtons = new JPanel();
        pnlButtons.setBounds(5, 70, 265, 265);
        pnlButtons.setBackground(new Color(220, 225, 230));
        pnlButtons.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 150), 1));
        pnlButtons.setLayout(null);
        
        add(pnlButtons);


           JTextField jtfDisplay = new JTextField();
        jtfDisplay.setBounds(5, 5, 255, 40);
        pnlDisplay.add(jtfDisplay);

        jtfDisplay.setFont(new Font("Arial", Font.BOLD, 16));
        jtfDisplay.setHorizontalAlignment(JTextField.RIGHT);
        JButton btnCE = new JButton("CE");
        btnCE.setBounds(10, 20, 180, 30);
        pnlButtons.add(btnCE);

    
        JButton btnDiv = new JButton("/");
        btnDiv.setBounds(205, 20, 50, 30);
        pnlButtons.add(btnDiv);

        JButton btnSete = new JButton("7");
        btnSete.setBounds(10, 70, 50, 30);
        pnlButtons.add(btnSete);

        JButton btnOito = new JButton("8");
        btnOito.setBounds(75, 70, 50, 30);
        pnlButtons.add(btnOito);

        JButton btnNove = new JButton("9");
        btnNove.setBounds(140, 70, 50, 30);
        pnlButtons.add(btnNove);

        JButton btnVezes = new JButton("X");
        btnVezes.setBounds(205, 70, 50, 30);
        pnlButtons.add(btnVezes);

        JButton btnQuatro = new JButton("4");
        btnQuatro.setBounds(10, 120, 50, 30);
        pnlButtons.add(btnQuatro);

        JButton btnCinco = new JButton("5");
        btnCinco.setBounds(75, 120, 50, 30);
        pnlButtons.add(btnCinco);

        JButton btnSeis = new JButton("6");
        btnSeis.setBounds(140, 120, 50, 30);
        pnlButtons.add(btnSeis);

        JButton btnSMenos = new JButton("-");
        btnSMenos.setBounds(205, 120, 50, 30);
        pnlButtons.add(btnSMenos);

        JButton btnUm = new JButton("1");
        btnUm.setBounds(10, 170, 50, 30);
        pnlButtons.add(btnUm);

        JButton btnDois = new JButton("2");
        btnDois.setBounds(75, 170, 50, 30);
        pnlButtons.add(btnDois);

        JButton btnTres = new JButton("3");
        btnTres.setBounds(140, 170, 50, 30);
        pnlButtons.add(btnTres);

        JButton btnMais = new JButton("+");
        btnMais.setBounds(205, 170, 50, 30);
        pnlButtons.add(btnMais);

        JButton btnZero = new JButton("0");
        btnZero.setBounds(10, 220, 115, 30);
        pnlButtons.add(btnZero);

        JButton btnPonto = new JButton(".");
        btnPonto.setBounds(140, 220, 50, 30);
        pnlButtons.add(btnPonto);

        JButton btnIgual = new JButton("=");
        btnIgual.setBounds(205,220 , 50, 30);
        pnlButtons.add(btnIgual);

        // Integrando a View (GUI) com o Controller
        CalcController controller = new CalcController();

        //--- Criando evento genérico para os botões
        ActionListener listener = new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String cmd = (((JButton) e.getSource()).getText());
                String novoTexto = controller.processarEntrada(cmd, jtfDisplay.getText());
                jtfDisplay.setText(novoTexto);
            }
            
        };

        // Adicionando o evento de listener para cada botão
        for(Component c: pnlButtons.getComponents()){
            if(c instanceof JButton jbtn){
                jbtn.addActionListener(listener);
            }
        }

    }
}

