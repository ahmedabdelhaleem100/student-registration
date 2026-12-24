import javax.swing.*;

public class studentDialog {
    private JPanel contentPane;
    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField emailField;
    private JTextField phoneField;

    // Return the panel
    public JPanel getDialogPanel() {
        return contentPane;
    }

    // Put student data in fields
    public void setStudentData(Object[] data) {

        idField.setText(data[0].toString());
        nameField.setText(data[1].toString());
        ageField.setText(data[2].toString());
        emailField.setText(data[3].toString());
        phoneField.setText(data[4].toString());

    }

    // Get student data
    public Object[] getStudentData() {

        return new Object[]{
                idField.getText(),
                nameField.getText(),
                ageField.getText(),
                emailField.getText(),
                phoneField.getText()
        };

    }
}
