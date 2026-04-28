package component;
import javax.swing.*;
public class JButton01 extends JFrame
{
	public JButton01()
	{
		//����
		super("����ͼ��");
		//���ô�С��λ��
		setBounds(20,20,500,300);
		//����رհ�ť���Թرմ���
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
		
	}
	public static void main(String [] args)
	{
		JButton01 f=new JButton01();
	
		Icon ic=new ImageIcon("src/chp8/component/icon.jpg");
		
		//����һ��û�����ֵİ�ť
		JButton jb1=new JButton();
		jb1.setBounds(80,20,60,40);
		//����һ����ͼ��İ�ť
		JButton jb2=new JButton(ic);
		jb2.setBounds(140,20,60,40);
		//����һ�������ֵİ�ť
		JButton jb3=new JButton("ȷ��");
		jb3.setBounds(200,20,60,40);
		//����һ����ͼ�������ֵİ�ť
		JButton jb4=new JButton("ȷ��",ic);
		jb4.setBounds(260,20,160,140);
		//����ͼ�����ֵ�λ��
		jb4.setHorizontalTextPosition(JButton.CENTER);
		jb4.setVerticalTextPosition(JButton.BOTTOM);

		//���ĸ���ť���뵽������
		f.getContentPane().add(jb1);
		f.getContentPane().add(jb2);
		f.getContentPane().add(jb3);
		f.getContentPane().add(jb4);
		
		f.getContentPane().setLayout(null);
		f.setVisible(true);
	}
}