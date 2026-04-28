import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.*;



public class TableDemo extends JFrame{
	private boolean DEBUG=true;
	public TableDemo()
	{
		super("TableDemo");
		MyTableModel myModel=new MyTableModel();
//		myModel.show();
		JTable table=new JTable(myModel);
		table.setPreferredScrollableViewportSize(new Dimension(500,700));
		
	}
	class MyTableModel extends AbstractTableModel
	{
		final String[] columnNames={"����","ѧ��","�Ա�","רҵ","����","���"};
		
		final Object[][] data={{"����","01","��","�����",new Integer(20),new Boolean(false)},{"����","02","��","�����",new Integer(29),new Boolean(true)},{"����","03","��","�������",new Integer(28),new Boolean(true)},{"��С��","04","Ů","���ݿ����",new Integer(22),new Boolean(false)},{"why","05","Ů","����",new Integer(24),new Boolean(true)}};

		@Override
		public int getRowCount() {
			// TODO Auto-generated method stub
			return data.length;
		}

		@Override
		public int getColumnCount() {
			// TODO Auto-generated method stub
			return columnNames.length;
		}

		@Override
		public Object getValueAt(int row, int col) {
			// TODO Auto-generated method stub
			return data[row][col];
		}
		public String getColumnName(int col)
		{
			return columnNames[col];
		}
		public Class getColumnClass(int c)
		{
			return getValueAt(0,c).getClass();
		}
		//ʹ�ñ����Ա༭
		public boolean isCellEditable(int row,int col)
		{
			if(col<2)
			{
				return false;
			}else
			{
				return true;
			}
		}
		//�ı䵥Ԫ���ֵ
		public void setValueAt(Object value,int row,int col)
		{
			if(DEBUG)
			{
				System.out.println("Setting value at "+row+","+col+" to"+value+" (an instance of"+value.getClass()+")");
			}
			if(data[0][col] instanceof Integer&&!(value instanceof Integer))
			{
				try {
					data[row][col]=new Integer(value.toString());
					fireTableCellUpdated(row,col);
				} catch (NumberFormatException e) {
					// TODO: handle exception
					JOptionPane.showMessageDialog(TableDemo.this, "The \""+getColumnName(col)+"\" column accepts only integer values.");
				}
			}else
			{
				data[row][col]=value;
				fireTableCellUpdated(row,col);
			}
			if(DEBUG)
			{
				System.out.println("New value fo data:");
				int numRows=getRowCount();
				int numCols=getColumnCount();
				for(int i=0;i<numRows;i++)
				{
					System.out.print("   row"+i+":");
					for(int j=0;j<numCols;j++)
					{
						System.out.println("   "+data[i][j]);
					}
					System.out.println();
				}
				System.out.println("--------------------------");
			}
		}
		public void show()
		{
			if(DEBUG)
			{
				System.out.println("New value fo data:");
				int numRows=getRowCount();
				int numCols=getColumnCount();
				for(int i=0;i<numRows;i++)
				{
					System.out.print("   row"+i+":");
					for(int j=0;j<numCols;j++)
					{
						System.out.println("   "+data[i][j]);
					}
					System.out.println();
				}
				System.out.println("--------------------------");
			}
		}
	}
	
	public static void main(String [] args)
	{
		TableDemo frame=new TableDemo();
		frame.pack();
		frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
	
}
