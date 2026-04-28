import javax.swing.*;
import javax.swing.ImageIcon.*;
public class JFrame_2 extends JFrame
{
	public JFrame_2()
	{
		//����
		super("����ͼ��");
		//���ô�С��λ��
		setBounds(20,20,500,300);
		//����رհ�ť���Թرմ���
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//����ͼ��
		ImageIcon icon=new ImageIcon("src/chp8/icon.jpg");
		setIconImage(icon.getImage());
	}
	public static void main(String [] args)
	{
		JFrame_2 f=new JFrame_2();
		f.setVisible(true);
	}
}