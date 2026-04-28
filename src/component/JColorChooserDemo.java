package component;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
public class JColorChooserDemo
{
    public static void main(String[] args)
    {
        JFrame frame=new JFrame("颜色选择器");
        frame.setLayout(new FlowLayout());
        final JLabel jl = new JLabel("Java程序设计");
        jl.setFont(new Font("宋体",Font.BOLD, 32));
        JButton jb = new JButton("改变颜色");
        jb.addActionListener(new ActionListener(){

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JColorChooser jcc=new JColorChooser();
		        Color color = jcc.showDialog(null,"颜色选择器",Color.white);
		        jl.setForeground(color);
			}
        	
        });
        frame.add(jl);
        frame.add(jb);
        //JColorChooser.showDialog(frame,"颜色选择器",Color.white);
        //设置窗口的关闭动作、标题、大小位置以及可见性等
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setBounds(100,100,400,200);
        frame.setVisible(true);
    }
}