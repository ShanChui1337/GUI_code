package component;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class JCheckBox02 extends JFrame
{
	public JCheckBox02()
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
		JCheckBox02 f=new JCheckBox02();
		f.getContentPane().setLayout(null);
		
		JPanel p=new JPanel();
		p.setBounds(20,20,300,100);
		p.setBorder(BorderFactory.createTitledBorder("����Ϊ��ѡ��ʾ��"));
		p.setLayout(null);
	
		JCheckBox jc1=new JCheckBox("��һ��");  
		jc1.setBounds(10,20,80,50);
		JCheckBox jc2=new JCheckBox("�ڶ���");  
		jc2.setBounds(100,20,80,50);
		JCheckBox jc3=new JCheckBox("������");  
		jc3.setBounds(190,20,80,50);
		
		p.add(jc1);
		p.add(jc2);
		p.add(jc3);
		
		f.getContentPane().add(p);
		
		
		f.setVisible(true);
	}
}
		