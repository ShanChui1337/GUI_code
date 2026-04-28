import java.awt.*;      //�����
import javax.swing.*;     //�����
public class Simple {     // ������
  JFrame frame;
  JButton button;	
  public Simple() {
	frame=new JFrame("����һ���򵥵�javaӦ�ó���ʵ��");
	button=new JButton("��ť");
	frame.add(button);
	button.setBackground(Color.green);
	frame.setSize(300,200);
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setVisible(true);
  }	
  public static void main(String[] s) {
    //JFrame.setDefaultLookAndFeelDecorated(true);
	new Simple();
  }
}
