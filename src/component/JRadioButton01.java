package component;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class JRadioButton01 extends JFrame
{
    public JRadioButton01()
    {
        super("���Ե�ѡť");
        setBounds(20,20,500,200);
        getContentPane().setLayout(null);
    }
    public static void main(String [] args)
    {
        JRadioButton01 f=new JRadioButton01();
        
        JPanel p=new JPanel();
        p.setBounds(50,50,300,100);       
        JRadioButton jr1=new JRadioButton("����");
        jr1.setBounds(20,20,80,50);
        JRadioButton jr2=new JRadioButton("�ϵ»�");
        jr2.setBounds(80,20,80,50);
        JRadioButton jr3=new JRadioButton("����2",true);
        jr3.setBounds(140,20,80,50);
        JRadioButton jr4=new JRadioButton("�ϵ»�2");
        jr4.setBounds(220,20,80,50);
        
        p.add(jr1);
        p.add(jr2);
        p.add(jr3);
        p.add(jr4);
        
        
        f.getContentPane().add(p);
        f.setVisible(true);
    }
}
