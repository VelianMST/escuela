package calcventanas;
import java.awt.event.*;
import javax.swing.*;
public class operaciones extends JFrame implements ActionListener{
    JButton boton1;
    JButton boton2;
    JButton boton3;
    JButton boton4;
    JButton boton0;
    public operaciones(){
    setLayout(null);
    boton0 = new JButton("fin");
    boton0.setBounds(50,30,100,30);
    add(boton0);
    
    boton1 = new JButton("suma");
    boton1.setBounds(100,100,100,30);
    add(boton1);
    
    boton2 = new JButton("resta");
    boton2.setBounds(100,200,100,30);
    add(boton2);
    
    boton3 = new JButton("multiplicacion");
    boton3.setBounds(100,300,100,30);
    add(boton3);
    
    boton4 = new JButton("division");
    boton4.setBounds(100,400,100,30);
    add(boton4);
    
    
    
    setBounds(100,100,300,500);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    boton0.addActionListener(this);
    
    setBounds(100,100,300,500);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    boton1.addActionListener(this);
    
    setBounds(100,100,300,500);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    boton2.addActionListener(this);
    
    setBounds(100,100,300,500);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    boton3.addActionListener(this);
    
    setBounds(100,100,300,500);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    boton4.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        String cadb = evento.getActionCommand();
        if (cadb.equals("suma")){
        dispose();
        vsumita alt = new vsumita();
        } else if (cadb.equals("resta")){
        dispose();
        vresta alt = new vresta();
        } else         if (cadb.equals("multiplicacion")){
        dispose();
        vmultiplicacion alt = new vmultiplicacion();
        } else         if (cadb.equals("division")){
        dispose();
        vdivision alt = new vdivision();
        } else    if (cadb.equals("fin")){
        dispose();
    }
  }
}
