package component;

import javax.swing.*;
import java.awt.event.*;
import java.io.File;

public class JFileChooser01 extends JFrame implements ActionListener {
	JTextField jt;

	public JFileChooser01() {
		super("�����ļ�ѡ��");
		setBounds(20, 20, 500, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public static void main(String[] args) {
		JFileChooser01 f = new JFileChooser01();
		f.getContentPane().setLayout(null);

		JButton jb = new JButton("ѡ���ļ�");
		jb.setBounds(20, 20, 80, 50);
		jb.addActionListener(f);

		f.jt = new JTextField();
		f.jt.setBounds(120, 20, 200, 50);

		f.getContentPane().add(jb);
		f.getContentPane().add(f.jt);

		f.setVisible(true);

	}

	public void actionPerformed(ActionEvent e) {
		// û��ָ���򿪵�Ŀ¼
		JFileChooser jf = new JFileChooser();
		// ��ָ����Ŀ¼,ע��ָ���Ҫ\\
		// JFileChooser jf=new JFileChooser("d:\\javawork");
		// �����ָ��Ĭ�ϴ�·��,��ʹ�����·�ʽ
		File fp = new File("d:\\javawork");
		jf.setCurrentDirectory(fp);
		// ���ñ���
		jf.setDialogTitle("��ѡ��һ���ļ�");
		// �ı�"��"��ť�ϵ�����
		jf.setApproveButtonText("ѡ��");

		// �ļ��Ի���Ĵ� ,������ֵ,����open������save�Ա���ķ�ʽ��
		int result = jf.showOpenDialog(this);

		// ȡ���ļ�����
		if (result == JFileChooser.APPROVE_OPTION) {
			File youfile = jf.getSelectedFile();
			jt.setText(youfile.getPath() + "\n" + youfile.getName());

		} else if (result == JFileChooser.CANCEL_OPTION) {
			jt.setText("��û��ѡ���κ��ļ�");
		}

	}

}
