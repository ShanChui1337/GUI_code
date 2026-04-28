package component;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class JButton02 extends JFrame
{
	public JButton02()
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
		JButton02 f=new JButton02();
		//����һ�������ֵİ�ť
		JButton jb1=new JButton("ȷ��(T)");
		jb1.setBounds(60,20,160,140);
		
		//���ÿ�ݷ�ʽ(ALT+T)
		jb1.setMnemonic('T');
		
		//��Ӱ�ť�¼�
		jb1.addActionListener(new myActionListener());

		f.getContentPane().add(jb1);
		
		f.getContentPane().setLayout(null);
		f.setVisible(true);
	}
}
class myActionListener implements ActionListener
{
	public void actionPerformed(ActionEvent e)
		{
			JFrame newf=new JFrame("�´���");
			newf.setBounds(100,100,500,300);
			newf.show();
		}
}