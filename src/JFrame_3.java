import javax.swing.*;
public class JFrame_3 extends JFrame
{
	public JFrame_3()
	{
		//����
		super("����ͼ��");
		//���ô�С��λ��
		setBounds(20,20,500,300);
		//����رհ�ť���Թرմ���
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//ȥ����󻯰�ť
		setResizable(false);
		
	}
	public static void main(String [] args)
	{
		JFrame_3 f=new JFrame_3();
		f.setVisible(true);
	}
}