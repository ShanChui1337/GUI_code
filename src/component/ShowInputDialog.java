package component;
import javax.swing.*;
public class ShowInputDialog {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO �Զ����ɷ������
     JFrame frm=new JFrame("dialog test");
     frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      String str=(String) JOptionPane.showInputDialog(frm,"Input message");
      System.out.println("���ص�ֵΪ��"+str);
     frm.setBounds(10,10,100,100);
     frm.setVisible(true);
	}

}
