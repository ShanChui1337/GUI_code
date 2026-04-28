package component;
import javax.swing.*;
public class ShowOptionDialog {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO �Զ����ɷ������
     JFrame frm=new JFrame("dialog test");
     frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     Object[] options = {"ȷ��(O)","ȡ��(C)","����(H)"};
     frm.setBounds(10,10,300,300);
     frm.setVisible(true);
     int response=JOptionPane.showOptionDialog(frm, "���Ǹ�ѡ��Ի����û�����ѡ���Լ��İ�ť�ĸ���", "ѡ��Ի������",JOptionPane.YES_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
     if(response==0)
     { 
     frm.setTitle("�������˵�OK��ť ");
     }
     else if(response==1)
     { 
     frm.setTitle("�������˵�Cancel��ť ");
     }
     else if(response==2)
     { 
     frm.setTitle("�������˵�Help��ť ");
     }  
	}

}
