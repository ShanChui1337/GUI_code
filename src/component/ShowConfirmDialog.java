package component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
public class ShowConfirmDialog {

	/**
	 * @param args
	 * @throws UnsupportedLookAndFeelException 
	 * @throws IllegalAccessException 
	 * @throws InstantiationException 
	 * @throws ClassNotFoundException 
	 */
	public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, UnsupportedLookAndFeelException {
		// TODO �Զ����ɷ�����
		
	//UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel")	;
     JFrame frm=new JFrame("dialog test");
     frm.setLayout(new FlowLayout());
     frm.setBounds(10,10,500,100);
     frm.setVisible(true);
     frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     int response;
     response = JOptionPane.showConfirmDialog(frm,"�Ƿ�ɾ��ѡ�е��ļ�","��ʾ��",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
    System.out.println("���ص�ֵΪ��"+response);
   
	}

}

