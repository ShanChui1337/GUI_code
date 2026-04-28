import javax.swing.*;
import java.awt.*;
public class MenuTest extends JFrame {
    public MenuTest(int width,int height) {

        setSize(width,height);//���ÿ�ܴ�С
        setTitle("Frame������");//���ÿ�ܱ���

        //�������ʾ����Ļ����
        Toolkit kit= Toolkit.getDefaultToolkit();
        Dimension screenSize=kit.getScreenSize();
        int x=(screenSize.width-width)/2;
        int y=(screenSize.height-height)/2;
        setLocation(x,y);//���ÿ��λ��
			  JMenuBar mb = new JMenuBar();
			  JMenu fileMenu = new JMenu("��ʾ");
			  JMenu pullRightMenu = new JMenu("�ʺ�");
			  JMenuItem item1 = new JMenuItem("��ӭ");
			  JMenuItem item2 = new JMenuItem("�˳�");
			  fileMenu.add(item1);
			  fileMenu.addSeparator();
			  fileMenu.add(pullRightMenu);
			  fileMenu.add(item2);
			  pullRightMenu.add(new JCheckBoxMenuItem("���Ϻã�"));
			  pullRightMenu.add(new JCheckBoxMenuItem("����ã�"));
			  pullRightMenu.add(new JCheckBoxMenuItem("�����ټ���"));
			  mb.add(fileMenu);   
			  setJMenuBar(mb);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     }

    public static void main(String args[]) {
        MenuTest frame=new MenuTest(400,300);
    }
} 