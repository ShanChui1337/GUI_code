package component;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class JLabelDemo01 extends JFrame implements ActionListener
{
    JLabel jl1;
    public JLabelDemo01()
    {
        setBounds(20,20,500,300);
        getContentPane().setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);              
    }
    public static void main(String [] args)
    {
        JLabelDemo01 f=new JLabelDemo01();
        f.getContentPane().setLayout(null);
        //������
        f.jl1=new JLabel("���");

        f.jl1.setBounds(20,20,150,50);
        
        JButton jb=new JButton("ȷ��");
        jb.setBounds(250,20,100,50);
        jb.addActionListener(f);
        
       
        f.getContentPane().add(f.jl1);
        f.getContentPane().add(jb);
                
        f.setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        jl1.setHorizontalAlignment(JLabel.RIGHT);
        jl1.setVerticalAlignment(JLabel.TOP);  
        jl1.setText("hello world!");  
        Icon ic=new ImageIcon("src/chp8/component/icon.jpg");
        jl1.setIcon(ic);    
    }    
}
