package component;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class JTextField01 extends JFrame
{
    {
        setBounds(20,20,500,300);
        getContentPane().setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);              
    }
    public static void main(String [] args)
    {
        JTextField01 f=new JTextField01();
        f.getContentPane().setLayout(new BorderLayout());
        
        JPanel p1=new JPanel();
        p1.setLayout(new GridLayout(4,2));
      
        p1.setBorder(BorderFactory.createTitledBorder("��Ļ�������"));
        JLabel l1=new JLabel("����:");
        JLabel l2=new JLabel("�Ա�:");
        JLabel l3=new JLabel("���:");
        JLabel l4=new JLabel("����:");
        
        JTextField t1=new JTextField();
        JTextField t2=new JTextField(2);
        JTextField t3=new JTextField("175cm");
        JTextField t4=new JTextField("50kg-̫����",10);
        
        p1.add(l1);
        p1.add(t1);
        p1.add(l2);
        p1.add(t2);
        p1.add(l3);
        p1.add(t3);
        p1.add(l4);
        p1.add(t4);
   
        f.getContentPane().add(p1);
        f.pack();
        f.show();
    }
        

}
