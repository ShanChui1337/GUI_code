import java.awt.*;
import javax.swing.*;
class WindowFlow extends JFrame 
{  
    WindowFlow(String s) 
    { 
      super(s);
      Container  contenetPane=this.getContentPane();
      FlowLayout flow=new FlowLayout(FlowLayout.LEFT,10,18);

      contenetPane.setLayout(flow);
      for(int i=1;i<=10;i++) 
         { 
           contenetPane.add(new JButton("i am "+i));
         }
      setBounds(100,100,150,120);
      setSize(400,200);
      setVisible(true);
      setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    public static void main(String args[])
    { 
       WindowFlow win=new WindowFlow("FlowLayout���ִ���");
    }
}