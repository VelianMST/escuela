package calcventanas;
import java.awt.event.*;
import javax.swing.*;
public class vmultiplicacion extends JFrame implements ActionListener{
    JButton botoncitos,botoncitor;
    private JTextField textito1;
    private JTextField textito2;
    public vmultiplicacion(){
    setLayout(null);
    setBounds(100,200,300,800);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    textito1 = new JTextField();
    textito1.setBounds(20,50, 100, 30);
    add(textito1);
    
    textito2 = new JTextField();
    textito2.setBounds(20,90, 100, 30);
    add(textito2);
    
    botoncitos= new JButton ("multiplicar");
    botoncitos.setBounds(20, 300, 100, 30);
    botoncitos.addActionListener(this);
    add(botoncitos);
    
    botoncitor= new JButton ("regresar");
    botoncitor.setBounds(20, 360, 100, 30);
    botoncitor.addActionListener(this);
    add(botoncitor);
    
    setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent evento) {
        if(evento.getActionCommand().equals("regresar")){
        dispose();
        operaciones aparece=new operaciones();
        } else 
            if (evento.getActionCommand().equals("multiplicar")){
            metoditos objetito = new metoditos();
            objetito.setDatito1(Integer.parseInt(textito1.getText()));
            objetito.setDatito2(Integer.parseInt(textito2.getText()));
            JOptionPane.showMessageDialog(null, objetito.multiplicacion());
            }
    }
}