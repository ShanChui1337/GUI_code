package pratice;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Notepad extends JFrame  {
	public Notepad(){
		setLayout(new FlowLayout(FlowLayout.LEFT,5,0));
		//JButton a1 = new JButton("�ļ�");
		add(new JButton("�ļ���F��"));
		add(new JButton("�༭��E��"));
		add(new JButton("��ʽ��D��"));
		add(new JButton("�鿴��V��"));
		add(new JButton("������H��"));
	}
public static void main(String[] args){
	Notepad frame = new Notepad( );
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		frame.pack();
		frame.getContentPane();
		frame.setTitle("���±�");
}
}
