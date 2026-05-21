package llamarventanitas;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

public class priverventanita extends JFrame implements ActionListener{
    JButton boton1;

    public priverventanita()  {
        setLayout(null);
        
        boton1 = new JButton("llamar");
        boton1.setBounds(100,100,100,30);
        add(boton1);
        
        setBounds(100, 100, 300, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        boton1.addActionListener(this);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cadenita = e.getActionCommand();
        if(cadenita.equals("llamar")){
            dispose();
            laotraventana laotraventanita = new laotraventana();
        }
    }
}