import java.awt.*;
import javax.swing.*;
	
public class FrameWithPanel01 extends JFrame {
  	public static void main(String args[ ]){
		FrameWithPanel01 fr = new FrameWithPanel01("Hello !");
		fr.setSize(200,200);
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    JPanel rootpane =(JPanel) fr.getContentPane();
	    rootpane.setLayout(null);
	    JPanel pan = new JPanel();
	    pan.setSize(200,50);
	    pan.setBackground(Color.yellow);
	    //pan.setLayout(new GridLayout(2,1));
	    pan.add(new JButton("ȷ��"));
	    //fr.setContentPane(pan);
        rootpane.add(pan);
		fr.setVisible(true);
}
  public FrameWithPanel01(String str){
	super(str);
	}
}	