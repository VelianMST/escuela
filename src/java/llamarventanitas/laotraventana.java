package llamarventanitas;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

public class laotraventana extends JFrame implements ActionListener{
        JButton boton2;
    public laotraventana() {

        setLayout(null);
        
        boton2 = new JButton("regresar");
        boton2.setBounds(20,30,100,30);
        boton2.addActionListener(this);
        add(boton2);
        
        setBounds(100, 100, 300, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cadenita = e.getActionCommand();
        if(cadenita.equals("regresar")){
            dispose();
            priverventanita regresoventanita = new priverventanita();
        }
    }
    
}
