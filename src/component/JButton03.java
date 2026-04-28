package component;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class JButton03 extends JFrame
{
	public JButton03()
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
		JButton03 f=new JButton03();
		//����һ�������ֵİ�ť
		JButton jb1=new JButton("ȷ��(C)");
		jb1.setBounds(60,20,100,80);
		
		//�����ڶ��������ֵİ�ť
		JButton jb2=new JButton("ȡ��(E)");
		jb2.setBounds(360,20,100,80);
		
		//���ÿ�ݷ�ʽ(ALT+T)
		jb1.setMnemonic('C');
		jb2.setMnemonic('E');
		
		//����Ĭ�ϰ�ť
		f.getRootPane().setDefaultButton(jb2);
		//��Ӱ�ť�¼�
		jb1.addActionListener(new myActionListener1());
		jb2.addActionListener(new myActionListener2());
		
		f.getContentPane().add(jb1);
		f.getContentPane().add(jb2);
		
		
		f.getContentPane().setLayout(null);
		f.setVisible(true);
	}
}
class myActionListener1 implements ActionListener
{
	public void actionPerformed(ActionEvent e)
		{
			JFrame newf=new JFrame("�´���1");
			newf.setBounds(100,100,500,300);
			newf.setVisible(true);
		}
}
class myActionListener2 implements ActionListener
{
	public void actionPerformed(ActionEvent e)
		{
			JFrame newf=new JFrame("�´���2");
			newf.setBounds(100,100,500,300);
			newf.setVisible(true);
		}
}