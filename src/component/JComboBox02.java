package component;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class JComboBox02 extends JFrame implements ItemListener,ActionListener
{
    String [] fontsize={"12","14","16","18","20","22","24","26","28"};
    String defaultMessage="��ѡ���ֱ���������ִ�С";
    Font font=null;
    JComboBox jcb=null;
    JLabel label=null;
    public JComboBox02()
    {
        super("���������б��");
        setBounds(20,20,600,400);
        getContentPane().setLayout(null);        
    }
    public static void main(String [] args)
    {
        JComboBox02 f=new JComboBox02();
        
        f.font=new Font("SansSerif",Font.PLAIN,12);
        
        f.label=new JLabel("�й�����");
        f.label.setBounds(300,20,180,50);
        f.label.setFont(f.font);
        

       
        f.jcb=new JComboBox(f.fontsize);
        f.jcb.setBorder(BorderFactory.createTitledBorder("�б�"));
        f.jcb.setBounds(20,20,180,50);
        f.jcb.setEditable(true);
        ComboBoxEditor editor=f.jcb.getEditor();
        f.jcb.configureEditor(editor,f.defaultMessage);
        f.jcb.addItemListener(f);
        f.jcb.addActionListener(f);
        
        
        f.getContentPane().add(f.jcb);
        f.getContentPane().add(f.label);
        
        f.show();
    }
    public void actionPerformed(ActionEvent e)
    {
        boolean isaddItem=true;
        int fontsize=0;
        String tmp=(String)jcb.getSelectedItem();
        try
        {
            fontsize=Integer.parseInt(tmp);
            for(int i=0;i<jcb.getItemCount();i++)
            {
                if(jcb.getItemAt(i).equals(tmp))
                {
                    isaddItem=false;
                    break;
                }
            }
            if(isaddItem)
            {
                jcb.insertItemAt(tmp,0);
            }
            font=new Font("SansSerif",Font.PLAIN,fontsize);
            label.setFont(font);
        }
        catch(NumberFormatException ne)
        {
            jcb.getEditor().setItem("�������Ϊ�����������������");
        }
    }
    public void itemStateChanged(ItemEvent e)
    {
        if(e.getStateChange()==ItemEvent.SELECTED)
        {
            int fontsize=0;
            try
            {
                fontsize=Integer.parseInt((String)e.getItem());
                label.setText("Ŀǰ���δ�С:"+fontsize);
            }catch(NumberFormatException ne)
            {
            }
        }
    }
}
     
