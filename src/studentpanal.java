import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.GridLayout;

public class studentpanal extends JFrame {

    private JPanel mainpanal;
    private JTable studenttable;
    private JButton addButton;
    private JButton deleteButton;
    private JButton editButton;

    public studentpanal(){
        setTitle("student registration system ");
        setSize(800,600);

        setContentPane(mainpanal);

        String[] columnNames ={"id", "name", "age", "email", "phone"};
        DefaultTableModel model =new DefaultTableModel(columnNames,0);
        studenttable.setModel(model);

        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});
        model.addRow( new Object[]{"1","AHMED", "20","MCV@gmail.com","01023597412"});

        addButton.addActionListener(e -> {

            studentDialog dialog = new studentDialog();

            int result = JOptionPane.showConfirmDialog(
                    this,
                    dialog.getDialogPanel(),
                    "Add New Student",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {

                model.addRow(dialog.getStudentData());

                JOptionPane.showMessageDialog(this, "Student Added!");
            }
        });

        editButton.addActionListener(e -> {

            int selectedRow = studenttable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a student first!");
                return;
            }

            int row = studenttable.convertRowIndexToModel(selectedRow);

            Object[] oldData = new Object[5];

            for (int i = 0; i < 5; i++) {
                oldData[i] = model.getValueAt(row, i);
            }

            studentDialog dialog = new studentDialog();

            dialog.setStudentData(oldData);

            int result = JOptionPane.showConfirmDialog(
                    this,
                    dialog.getDialogPanel(),
                    "Edit Student",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {

                Object[] newData = dialog.getStudentData();

                for (int i = 0; i < 5; i++) {
                    model.setValueAt(newData[i], row, i);
                }

                JOptionPane.showMessageDialog(this, "Student Updated!");

            }

        });

        deleteButton.addActionListener(e -> {

            int row = studenttable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a student!");
                return;
            }

            row = studenttable.convertRowIndexToModel(row);

            int result = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Delete Student",
                    JOptionPane.YES_NO_OPTION
            );

            if (result == JOptionPane.YES_OPTION) {
                model.removeRow(row);
            }

        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }

}
