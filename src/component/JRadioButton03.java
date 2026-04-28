package component;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class JRadioButton03 extends JFrame implements ItemListener
{
    static JRadioButton jr1;
    static JRadioButton jr2;
    static JRadioButton jr3;
    
    public JRadioButton03()
    {
        super("���Ե�ѡť");
        setBounds(20,20,600,400);
        getContentPane().setLayout(null);
    }
    public static void main(String [] args)
    {
        JRadioButton03 f=new JRadioButton03();
        
        JPanel p=new JPanel();
        p.setBounds(50,50,200,200);       
        p.setBackground(Color.CYAN);
        
        ButtonGroup bg1=new ButtonGroup();
        
        jr1=new JRadioButton("����");
        jr1.setBounds(20,20,80,50);
        jr1.addItemListener(f);
        jr2=new JRadioButton("�ϵ»�");
        jr2.setBounds(80,20,80,50);
        jr2.addItemListener(f);
        jr3=new JRadioButton("����1");
        jr3.setBounds(140,20,80,50);
        jr3.addItemListener(f);
        
        bg1.add(jr1);
        bg1.add(jr2);
        bg1.add(jr3);
        
        p.add(jr1);
        p.add(jr2);
        p.add(jr3);
    
        f.getContentPane().add(p);
        f.setVisible(true);
    }
    public void itemStateChanged(ItemEvent e)
	{
			//�ж��Ƿ�ѡ��
			System.out.println(e.getStateChange());
			//�൱��getSource,���ش����¼�������������ж��Ǹ��齨�����¼�
			System.out.println(e.getSource());
			if (e.getSource()== jr1)
			{
				System.out.println("jr1");
			}
			if (e.getSource()== jr2)
			{
				System.out.println("jr2");
			}
			if (e.getSource()== jr3)
			{
				System.out.println("jr3");
			}
			
	}
}
