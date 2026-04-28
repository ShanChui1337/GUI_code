import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class JFrame_1 extends JFrame
{
	public JFrame_1()
	{
		//����
		super("�ҵĵ�һ��JFrame����");
		//���ô�С��λ��
		//setBounds(100,100,500,300);
		setSize(500,300);
		//����رհ�ť���Թرմ���
//		addWindowListener(new WindowAdapter()
//		{
//			public void windowClosing(WindowEvent e)
//			{
//				System.exit(0);
//			}
//		});
		
		//�ڶ��ַ���  ����رհ�ť���Թرմ���
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}
	public static void main(String [] args)
	{
		JFrame_1 f=new JFrame_1();
		f.setVisible(true);
	}
}