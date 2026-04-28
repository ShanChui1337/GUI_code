import java.awt.*;
import java.awt.event.* ;

import javax.swing.*;

public class TestButton{
    public static void main(String args[ ]){
		JFrame f = new JFrame("Test");
		f.setSize(200,100);
		f.setLayout(new FlowLayout(FlowLayout.CENTER));
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JButton b = new JButton("Press Me!");
		b.addActionListener(new ActionListener(){

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.out.println("Action occurred");
				System.out.println("Button's label is:"+
				                       e.getActionCommand());
				//JOptionPane.showInputDialog("dd");
			}
			
			
		}); //ע��������¼���������
		
		f.add(b);
		f.setVisible(true) ;
	}
 }

