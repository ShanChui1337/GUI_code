package component;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class JPasswordField01 extends JFrame
{
	public JPasswordField01()
	{
		setBounds(20,20,500,300);
		getContentPane().setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);              
	}
	public static void main(String [] args)
	{
		JPasswordField01 f=new JPasswordField01();
		f.getContentPane().setLayout(new BorderLayout());
		
		JPanel p1=new JPanel();
		p1.setLayout(new GridLayout(2,2));
		p1.setBorder(BorderFactory.createTitledBorder("�¼�������"));
		JLabel l1=new JLabel("����:");
		JLabel l2=new JLabel("�����,��enter==>");
		final JLabel l3=new JLabel("");
		final JPasswordField t1=new JPasswordField();
		t1.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				final char [] thestr=t1.getPassword();
				final String str=new String(thestr);
				l3.setText(str);
			}	
		});
		p1.add(l1);
		p1.add(t1);
		p1.add(l2);
		p1.add(l3);
		f.getContentPane().add(p1);
		f.pack();
		f.setVisible(true);
	}
}
		
		
		
