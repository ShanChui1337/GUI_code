package pratice;
import java.awt.*;
import javax.swing.*;

public class FlowLayyoutWindow extends JFrame{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public FlowLayyoutWindow(){
		setLayout(new FlowLayout(FlowLayout.LEFT,15,0));
		add(new JLabel("�ļ�(F)"));
		add(new JLabel("�༭(E)"));
		add(new JLabel("��ʽ(O)"));
		add(new JLabel("�鿴(V)"));
		add(new JLabel("����(H)"));
	}
	
	public static void main(String[] args) {
		FlowLayyoutWindow window=new FlowLayyoutWindow();
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setTitle("�½�  �ı��ĵ�.text-���±�");
		window.pack();
		window.setVisible(true);
		
	}
		
}