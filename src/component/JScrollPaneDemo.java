package component;/*
 * ������ 
 */
import javax.swing.*;
public class JScrollPaneDemo extends JFrame{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	JTextArea jta = null;
	JScrollPane jsp = null;
	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		JScrollPaneDemo d = new JScrollPaneDemo();
	}
	public JScrollPaneDemo() 
	  {
		jta = new JTextArea();
		/* 
     * JScrollPane(Component view, int vsbPolicy, int hsbPolicy) 
     * ����һ�� JScrollPane��������ͼ�����ʾ��һ��jta�ӿ��У���ͼλ��ʹ��һ�Թ��������ơ� 
     * vsbPolicy ���ڴ�ֱ����������ʾ���ԡ�Ĭ��Ϊ ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED�� 
     * hsbPolicy ����ˮƽ����������ʾ���ԡ�Ĭ��Ϊ ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED�� 
     * ������ʾˮƽ�Ĺ�������ʹ�� JScrollPane.HORIZONTAL_SCROLLBAR_NEVER 
     * ������ʾ��ֱ����Ĺ�������ʹ�� JScrollPane.VERTICAL_SCROLLBAR_NEVER 
     * 
     * ���������Ҫ��ʾ��������Ĺ��������򲻿�ֱ������ 
     * jsp = new JScrollPane(jta); 
     * ��ʾЧ����ͬ 
     * 
     * �������Ǹ�����Ҫ��ʾ������Ҫ��ʱ���򲻻���ʾ 
     */
		jsp = new JScrollPane(jta, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		//   this.add(jta); 
		this.add(jsp);
		this.setTitle("�������ʾ��");
		this.setSize(400, 300);
		//���ô��ھ�����ʾ 
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//��ֹ�û��ı䴰���С 
		setResizable(false);
		this.setVisible(true);
	}
}