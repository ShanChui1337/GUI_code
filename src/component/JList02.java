package component;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Vector;
import javax.swing.event.*;
public class JList02 extends JFrame implements ListSelectionListener
{
	JList lt=null;
	JLabel jb=null;
	String [] s={"西瓜","苹果","草莓","西红柿","香蕉","葡萄"};
	public JList02()
	{
		super("测试窗口");
		setBounds(20,20,500,300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public static void main(String [] args)
	{
		JList02 f=new JList02();
		f.lt=new JList(f.s);
		f.lt.setVisibleRowCount(5);
		f.lt.setBorder(BorderFactory.createTitledBorder("水果"));
		f.lt.addListSelectionListener(f);
		f.jb=new JLabel();
		f.getContentPane().add(f.jb,BorderLayout.NORTH);
		f.getContentPane().add(new JScrollPane(f.lt),BorderLayout.CENTER);
		f.setVisible(true);
	}
	public void valueChanged(ListSelectionEvent e)
	{
		int tmp=0;
		String stmp="你目前选取是:";
		int [] index=lt.getSelectedIndices();
		for(int i=0;i<index.length;i++)
		{
			tmp=index[i];
			stmp=stmp+s[tmp]+"  ";
		}
		jb.setText(stmp);

	}
} 
