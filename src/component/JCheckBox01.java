package component;

import javax.swing.*;
import java.awt.event.*;
public class JCheckBox01 extends JFrame
{
	public JCheckBox01()
	{
		//����
		super("���Ը�ѡ��");
		//���ô�С��λ��
		setBounds(20,20,400,200);
		//����رհ�ť���Թرմ���
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public static void main(String [] args)
	{
		JCheckBox01 f=new JCheckBox01();
		
				
		
		//���췽��

		JCheckBox jc1=new JCheckBox("��һ��",true);  //�������г�ʼ״̬
		jc1.setBounds(0,20,80,50);
		final JCheckBox jc2=new JCheckBox("�ڶ���");  //�������г�ʼ״̬
		jc2.setBounds(80,20,80,50);	
		JCheckBox jc3=new JCheckBox("������");  //�������г�ʼ״̬
		jc3.setBounds(160,20,80,50);
		JCheckBox jc4=new JCheckBox("���ĸ�");  //�������г�ʼ״̬
		jc4.setBounds(240,20,80,50);
		JCheckBox jc5=new JCheckBox("�����");  //�������г�ʼ״̬
		jc5.setBounds(320,20,80,50);

		f.getContentPane().add(jc1);
		f.getContentPane().add(jc2);
		f.getContentPane().add(jc3);
		f.getContentPane().add(jc4);
		f.getContentPane().add(jc5);
  		f.getContentPane().setLayout(null);
		f.setVisible(true);

		
		
	}
}


		