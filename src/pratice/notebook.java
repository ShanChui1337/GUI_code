package pratice;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class notebook extends JFrame {
	// ���±��ľ���ʵ����
	private static final long serialVersionUID = 1L;
	private JTextArea content;
	private String filePath = "";// ����·��Ϊ��
	Toolkit toolKit = Toolkit.getDefaultToolkit();

	public notebook(int width, int height) {
		// ����һ��JFrame���󣻲����������
		setTitle("���±�");
		setSize(width, height);// ���ÿ�ܴ�С
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Dimension screenSize = toolKit.getScreenSize();
		int x = (screenSize.width - width) / 2;
		int y = (screenSize.height - height) / 2;
		setLocation(x, y);// ���ÿ��λ��
		JMenuBar mb = new JMenuBar(); // �����˵���
		content = new JTextArea(); // ����������ı���
		content.setLineWrap(true);// �����Զ����й���
		content.setWrapStyleWord(true);// ������в����ֹ���
		JScrollPane scroll = new JScrollPane(content);
		add(scroll);
		// �˵����������
		JMenu fileJMenu = new JMenu("�ļ�(F)");
		JMenu editJMenu = new JMenu("�༭(E)");
		JMenu formatJMenu = new JMenu("��ʽ(O)");
		JMenu viewJMenu = new JMenu("�鿴(V)");
		JMenu helpJMenu = new JMenu("����(H)");
		mb.add(fileJMenu);
		mb.add(editJMenu);
		mb.add(formatJMenu);
		mb.add(viewJMenu);
		mb.add(helpJMenu);
		JMenuItem newitem = new JMenuItem("�½�(N)"); // �����ļ��˵��ϵĸ����˵����ӵ��˵���
		fileJMenu.add(newitem);
		JMenuItem openitem = new JMenuItem("��(O)");
		fileJMenu.add(openitem);
		JMenuItem saveitem = new JMenuItem("����(S)");
		fileJMenu.add(saveitem);
		JMenuItem saveasitem = new JMenuItem("���Ϊ(A)");
		fileJMenu.add(saveasitem);
		JMenuItem setitem = new JMenuItem("ҳ������(U)");
		fileJMenu.add(setitem);
		setitem.setEnabled(false);
		JMenuItem printitem = new JMenuItem("��ӡ(P)");
		fileJMenu.add(printitem);
		printitem.setEnabled(false);
		fileJMenu.addSeparator();
		JMenuItem exititem = new JMenuItem("�˳�(X)");
		fileJMenu.add(exititem);
		setJMenuBar(mb);
		setResizable(true);
		setVisible(true);
		// ��Ӽ�������ʵ���ļ��˵��ϵĸ����˵���Ĺ���
		// �½��˵���Ĺ���ʵ��
		newitem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String con = content.getText();
				if (!con.equals("")) {// �ı������ı���Ϊ��
					int result = JOptionPane.showConfirmDialog(null,
							("�Ƿ�Ҫ���棿"), ("�����ļ�..."),
							JOptionPane.YES_NO_CANCEL_OPTION);
					if (result == JOptionPane.NO_OPTION) {// ������
						content.setText("");
					}

					else if (result == JOptionPane.CANCEL_OPTION) {// ȡ���½�
					}

					else if (result == JOptionPane.YES_OPTION)// ѡ�񱣴�
					{
						JFileChooser jfc = new JFileChooser();// ����ѡ�񱣴�·�����ļ���
						FileNameExtensionFilter filter = new FileNameExtensionFilter(
								"�ı��ļ�(*.txt)", "txt");
						jfc.setSelectedFile(new File("*.txt"));// ����Ĭ�ϵ���չ��
						jfc.setFileFilter(filter);

						int bcf = jfc.showSaveDialog(null);

						if (bcf == JFileChooser.APPROVE_OPTION) {
							try {
								// �����ļ�
								BufferedWriter bfw = new BufferedWriter(
										new FileWriter(new File(jfc
												.getSelectedFile()
												.getAbsolutePath()
												)));
								filePath = jfc.getSelectedFile()
										.getAbsolutePath() + ".txt";// ��ȡ�ļ������·��
								bfw.write(con);// ���ļ�д������
								bfw.flush();
								bfw.close();// �ر������
							} catch (IOException ex) {
								Logger.getLogger(notebook.class.getName()).log(
										Level.SEVERE, null, ex);
							}
							content.setText("");// ����ı���
						}
					}
				}
			}

		});
		// �򿪲˵���Ĺ���ʵ��
		openitem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser jfc = new JFileChooser();// ����ѡ�񱣴�·�����ļ���
				FileNameExtensionFilter filter = new FileNameExtensionFilter(
						"�ı��ļ�(*.txt)", "txt");
				jfc.setFileFilter(filter);
				int bcf = jfc.showOpenDialog(null);
				filePath = jfc.getSelectedFile().getAbsolutePath();
				File file = new File(filePath);
				BufferedReader br = null;
				StringBuilder sb = new StringBuilder();
				if (bcf == JFileChooser.APPROVE_OPTION) {
					try {
						br = new BufferedReader(new FileReader(file));
						String str = null;
						while ((str = br.readLine()) != null) {
							sb.append(str).append("\n");
						}
						content.setText(sb.toString());
						setTitle(jfc.getSelectedFile().getName() + " - ��¼��");// �޸Ĵ��ڱ���
					} catch (FileNotFoundException e1) {
						e1.printStackTrace();
					} catch (IOException e1) {
						e1.printStackTrace();
					} finally {
						if (br != null) {
							try {
								br.close();
							} catch (IOException e1) {
								e1.printStackTrace();
							}
						}
					}
				}
			}
		});
		// ����˵���Ĺ���ʵ��
		saveitem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (filePath.equals("")) {// û��·��ʱ�������Ϊ
					JFileChooser jfc = new JFileChooser();// ����ѡ�񱣴�·�����ļ���
					FileNameExtensionFilter filter = new FileNameExtensionFilter(
							"�ı��ļ�(*.txt)", "txt");
					jfc.setFileFilter(filter);
					jfc.setSelectedFile(new File("*.txt"));// ����Ĭ�ϵ���չ��
					int bcf = jfc.showSaveDialog(null);// �������洰��

					if (bcf == JFileChooser.APPROVE_OPTION) {
						try {
							// �����ļ�
							BufferedWriter bfw = new BufferedWriter(
									new FileWriter(new File(jfc
											.getSelectedFile()
											.getAbsolutePath())));
							filePath = jfc.getSelectedFile().getAbsolutePath();
							bfw.write(content.getText());// ���ļ�д������
							setTitle(jfc.getSelectedFile().getName() + " - ��¼��");// �޸Ĵ��ڱ���
							bfw.flush();
							bfw.close();// �ر������
						} catch (IOException ex) {
							Logger.getLogger(notebook.class.getName()).log(
									Level.SEVERE, null, ex);
						}
					}
				} else {// ·����Ϊ��ʱ��������ԭ����·����
					try {
						// �����ļ�
						BufferedWriter bfw = new BufferedWriter(new FileWriter(
								new File(filePath)));
						bfw.write(content.getText());// ���ļ�д������
						bfw.flush();
						bfw.close();// �ر������
					} catch (IOException ex) {
						Logger.getLogger(notebook.class.getName()).log(
								Level.SEVERE, null, ex);
					}
				}
			}

		});
		// ���Ϊ�˵���Ĺ���ʵ��
		saveasitem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser jfc = new JFileChooser();// ����ѡ�񱣴�·�����ļ���
				FileNameExtensionFilter filter = new FileNameExtensionFilter(
						"�ı��ļ�(*.txt)", "txt");
				jfc.setFileFilter(filter);
				jfc.setSelectedFile(new File("*.txt"));// ����Ĭ�ϵ���չ��
				int bcf = jfc.showSaveDialog(null);// �������洰��

				if (bcf == JFileChooser.APPROVE_OPTION) {
					try {
						// �����ļ�
						BufferedWriter bfw = new BufferedWriter(new FileWriter(
								new File(jfc.getSelectedFile()
										.getAbsolutePath())));
						filePath = jfc.getSelectedFile().getAbsolutePath();
						bfw.write(content.getText());// ���ļ�д������
						setTitle(jfc.getSelectedFile().getName()+" - ��¼��");//�޸Ĵ��ڱ���
						bfw.flush();
						bfw.close();// �ر������
					} catch (IOException ex) {
						Logger.getLogger(notebook.class.getName()).log(
								Level.SEVERE, null, ex);
					}
				}
			}

		});

		// �˳��˵���Ĺ���ʵ��
		exititem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Object[] options = { "ȷ��", "ȡ��" };
				int option = JOptionPane.showOptionDialog(null, "ȷ��Ҫ�˳���",
						"�˳���ʾ....", JOptionPane.OK_CANCEL_OPTION,
						JOptionPane.WARNING_MESSAGE, null, options, options[0]);
				if (option == JOptionPane.OK_OPTION) {
					System.exit(0);
				}
			}

		});
	}

	public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, UnsupportedLookAndFeelException {
		UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		new notebook(600, 480);
	}
}
