package component;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class JCheckBox03 extends JFrame implements ItemListener
{
	static JCheckBox jc1=null;
	public JCheckBox03()
	{
		//����
		super("���Ը�ѡ��");
		//���ô�С��λ��
		setBounds(20,20,500,300);
		//����رհ�ť���Թرմ���
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public static void main(String [] args)
	{
		JCheckBox03 f=new JCheckBox03();
		f.getContentPane().setLayout(null);
				
		Icon ic=new ImageIcon("icon.jpg");

						
		jc1=new JCheckBox("��һ��");  
		jc1.setBounds(20,20,80,50);
		jc1.addItemListener(f);
		JCheckBox jc2=new JCheckBox("�ڶ���");  
		jc2.setBounds(20,70,80,50);
		jc2.addItemListener(f);
		JCheckBox jc3=new JCheckBox("������");  
		jc3.setBounds(20,120,80,50);
		jc3.addItemListener(f);
		
		TextField tf=new TextField();
		tf.setBounds(20,170,100,80);
				
		f.getContentPane().add(jc1);
		f.getContentPane().add(jc2);
		f.getContentPane().add(jc3);
		f.getContentPane().add(tf);
		
		
		f.setVisible(true);
	}
	public void itemStateChanged(ItemEvent e)
	{
			//�ж��Ƿ�ѡ��
			System.out.println(e.getStateChange());
			//�൱��getSource,���ش����¼�������������ж��Ǹ��齨�����¼�
		
			System.out.println(e.getSource());
			if (e.getSource()== jc1)
			{
				System.out.println("fasd");
			}
	}
}
		