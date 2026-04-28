package component;
import javax.swing.*;
public class ShowMessageDialog {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO �Զ����ɷ������
     JFrame frm=new JFrame("dialog test");
     frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     frm.setBounds(10,10,300,100);
     frm.setVisible(true);
     JOptionPane.showMessageDialog(frm,"������Ϣ","title",JOptionPane.QUESTION_MESSAGE);
   	}

}
