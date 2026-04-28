package component;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class JLabelDemo extends JFrame
{
    public JLabelDemo()
    {
    	setTitle("��ǩʾ��");
        setBounds(20,20,500,150);
        getContentPane().setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);              
    }
    public static void main(String [] args)
    {
    	JLabelDemo f=new JLabelDemo();
        f.getContentPane().setLayout(new GridLayout(2,3));
        
        Icon ic=new ImageIcon("src/chp8/component/icon.jpg");
        //����һ���յ�JLabel
        JLabel jl1=new JLabel();
        //����һ����ͼ���
        JLabel jl2=new JLabel(ic);
        //��ͼ�񣬲�ָ�����з�ʽ
        JLabel jl3=new JLabel(ic,JLabel.RIGHT);
        //������
        JLabel jl4=new JLabel("���");
        //�����ֲ�ָ������
        JLabel jl5=new JLabel("���",JLabel.LEFT);
        //ͼ�����ֲ�ָ������
        JLabel jl6=new JLabel("���",ic,JLabel.RIGHT);
        //�������������ͼ���λ��
        //jl6.setHorizontalTextPosition(JLabel.CENTER);
        //jl6.setVerticalTextPosition(JLabel.BOTTOM);
        f.getContentPane().add(jl1);
        f.getContentPane().add(jl2);
        f.getContentPane().add(jl3);
        f.getContentPane().add(jl4);
        f.getContentPane().add(jl5);
        f.getContentPane().add(jl6);
       
        f.setVisible(true);
    }    
}
