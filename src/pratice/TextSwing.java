package pratice;
import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.ImageIcon.*;
import javax.swing.event.MenuDragMouseEvent;
import javax.swing.event.MenuDragMouseListener;
 public class TextSwing extends JFrame {
		public TextSwing(){
			 setTitle("���±�");
			ImageIcon icon=new ImageIcon("Car/src/get.jpg");
		    setIconImage(icon.getImage());
		      //5���˵���ѡ�����ݡ���
			  JMenuBar mb = new JMenuBar();
			  JMenu fileMenu1 = new JMenu("�ļ�(F)");
			  JMenu fileMenu2 = new JMenu("�༭(E)");
			  JMenu fileMenu3 = new JMenu("��ʽ(O)");
			  JMenu fileMenu4 = new JMenu("�鿴(V)");
			  JMenu fileMenu5 = new JMenu("����(H)");
			  //�ļ�(F)�е������˵�����(7��)����
			  JMenuItem Menu_one1 = new JMenu("�½�(N)      CTRL+N");
			  Menu_one1.addActionListener(new MenuClieckHandler());
			  JMenuItem Menu_one2 = new JMenu("��(O)...      CTRL+O");
			  JMenuItem Menu_one3 = new JMenu("����(S)      CTRL+S");
			  JMenuItem Menu_one4 = new JMenu("���Ϊ(A)..");
			  JMenuItem Menu_one5 = new JMenu("ҳ������(U)..");
			  JMenuItem Menu_one6 = new JMenu("��ӡ(P)..  CTRL+P");
			  JMenuItem Menu_one7 = new JMenu("�˳�(X) ");
			  //�༭(E)�е������˵�����(11��)����
			  JMenuItem Menu_two1 = new JMenu("����(U)      CTRL+Z");
			  JMenuItem Menu_two2 = new JMenu("����(T)      CTRL+X");
			  JMenuItem Menu_two3 = new JMenu("����(C)      CTRL+C");
			  JMenuItem Menu_two4 = new JMenu("ճ��(P)      CTRL+V");
			  JMenuItem Menu_two5 = new JMenu("ɾ��(L)      DEL");
			  JMenuItem Menu_two6 = new JMenu("����(F)..      CTRL+F");
			  JMenuItem Menu_two7 = new JMenu("������һ��(N)   F3");
			  JMenuItem Menu_two8 = new JMenu("�滻(R)..   CTRL+H");
			  JMenuItem Menu_two9 = new JMenu("ת��(G)    ..  CTRL+G");
			  JMenuItem Menu_two10 = new JMenu("ȫѡ(A)      CTRL+A");
			  JMenuItem Menu_two11 = new JMenu("ʱ��/����(D)      F5");
			  //��ʽ(O)�е������˵�����(2��)����
			  JMenuItem Menu_three1 = new JMenu("�Զ�����(w)  ");
			  JMenuItem Menu_three2 = new JMenu("����(F)..");
			  //�鿴(V)�е������˵�����(1��)����
			  JMenuItem Menu_four1 = new JMenu("״̬��(S) ");
			  //����(H)�е������˵�����(2��)����
			  JMenuItem Menu_five1 = new JMenu("�鿴����(H)");
			  JMenu Menu_five2 = new JMenu("���ڼ��±�(A)");
			  //��5���˵�����ʾ������
			  mb.add(fileMenu1); 
			  mb.add(fileMenu2);
			  mb.add(fileMenu3);
			  mb.add(fileMenu4); 
			  mb.add(fileMenu5); 
			  //���ļ�(F)��(7��)�������˵����ݼ���"�ļ�"�˵���
			  fileMenu1.add(Menu_one1);
			  
			  fileMenu1.add(Menu_one2);
			  fileMenu1.add(Menu_one3);
			  fileMenu1.add(Menu_one4);
			  fileMenu1.add(Menu_one5);
			  fileMenu1.add(Menu_one6);
			  fileMenu1.add(Menu_one7);
			  fileMenu1.addSeparator();
			  //���༭(E)�е������˵�����(11��)�������˵����ݼ��롱�༭���˵���
			  fileMenu2.add(Menu_two1);
			  fileMenu2.add(Menu_two2);
			  fileMenu2.add(Menu_two3);
			  fileMenu2.add(Menu_two4);
			  fileMenu2.add(Menu_two5);
			  fileMenu2.add(Menu_two6);
			  fileMenu2.add(Menu_two7);
			  fileMenu2.add(Menu_two8);
			  fileMenu2.add(Menu_two9);
			  fileMenu2.add(Menu_two10);
			  fileMenu2.add(Menu_two11);
			  //�� ��ʽ(O)�е������˵�����(2��)���롰��ʽ���˵���
			  fileMenu3.add(Menu_three1);
			  fileMenu3.add(Menu_three2);
			  //���鿴(V)�е������˵�����(1��)���롱�鿴���˵���
			  fileMenu4.add(Menu_four1);
			  //������(H)�е������˵�����(2�����롰�������˵���
			  fileMenu5.add(Menu_five1); 
			  fileMenu5.add(Menu_five2);   
			  setJMenuBar(mb);
		}
public static void main(String[] args) {
	TextSwing window =new TextSwing();
	window.setSize(500, 300);
	window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	window.setVisible(true);
		}
	}

 class MenuClieckHandler implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println(e.getActionCommand());
		
	}

	
	 
 }

