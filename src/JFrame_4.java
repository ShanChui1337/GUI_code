import javax.swing.*;
public class JFrame_4 extends JFrame
{
	public JFrame_4()
	{
		//����
		super("����ͼ��");
		//���ô�С��λ��
		setBounds(100,100,500,300);
		//����رհ�ť���Թرմ���
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//�������
		//setUndecorated(true);//�����Խ�����С������󻯡��رհ�ť������������߽�Ҳû��
	}
	public static void main(String [] args)
	{
		JFrame_4 f=new JFrame_4();
		f.show();
	}
}