package component;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class JTextArea01 extends JFrame implements ActionListener
{
     JTextArea jt1=null;
     JButton b1,b2,b3;
     JScrollPane jsp;
    public JTextArea01()
    {
        setBounds(20,20,500,300);
        getContentPane().setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);              
    }
    public static void main(String [] args)
    {
        JTextArea01 f=new JTextArea01();
        f.getContentPane().setLayout(null);
     
        f.jt1=new JTextArea();
        //f.jt1.setBounds(20,20,300,80);
        //f.jt1.setLineWrap(true);//×Ô¶¯»»ÐÐ
        f.jsp = new JScrollPane(f.jt1);
        f.jsp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        f.jsp.setBounds(20, 20, 300, 80);
        f.b1=new JButton("copy");
        f.b1.addActionListener(f);
        f.b1.setBounds(20,110,80,30);
        f.b2=new JButton("paste");
        f.b2.addActionListener(f);
        f.b2.setBounds(120,110,80,30);
        f.b3=new JButton("cut");
        f.b3.addActionListener(f);
        f.b3.setBounds(220,110,80,30);
        
        f.getContentPane().add(f.jsp);
        f.getContentPane().add(f.b1);
        f.getContentPane().add(f.b2);
        f.getContentPane().add(f.b3);
        
      
        f.setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==b1)
        {
            jt1.copy();
        }
        if(e.getSource()==b2)
        {
            jt1.paste();
        }
        if(e.getSource()==b3)
        {
            jt1.cut();
        }
    }    
}
