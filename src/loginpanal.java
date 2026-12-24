import javax.swing.*;

public class loginpanal extends JFrame {
    private JPanel mainpanal;
    private JTextField username;
    private JPasswordField password;
    private JButton loginButton;
    private JButton exitButton;

    public loginpanal(){
        setTitle("student registration system ");
        setSize(400,300);

        setContentPane(mainpanal);

        loginButton.addActionListener(e -> {
            String usernameinput = username.getText();
            String passwordinput= password.getText();

            if (usernameinput .equals("admin")&& passwordinput.equals("admin")) {
                this.dispose();
                new studentpanal();


            }
         else
         {
             JOptionPane.showMessageDialog(mainpanal,"failed");
            }
            exitButton.addActionListener(e1 -> {System.exit(JFrame.EXIT_ON_CLOSE);});

        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);



    }



}
