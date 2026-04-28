package component;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class JComboBox01 extends JFrame
{
    public JComboBox01()
    {
        super("���������б��");
        setBounds(20,20,600,400);
        getContentPane().setLayout(null);
    }
    public static void main(String [] args)
    {
        JComboBox01 f=new JComboBox01();
        
        ComboBoxModel mode = new UserDefineComboBoxModel();
       
        JComboBox jcb=new JComboBox(mode);
        jcb.setBorder(BorderFactory.createTitledBorder("�б�"));
        jcb.setBounds(20,20,80,50);
        
        f.getContentPane().add(jcb);
        
        f.show();
    }
}
class UserDefineComboBoxModel extends AbstractListModel implements ComboBoxModel
{
    String item=null;
    String [] s={"����","�й�","����˹","�ձ�","����","����"};
    public Object getElementAt(int index)
    {
        return s[index++];
    }
    public int getSize()
    {
        return s.length;
    }
    public void setSelectedItem(Object anItem)
    {
        item=(String)anItem;
    }
    public Object getSelectedItem()
    {
        return item;
    }
}
