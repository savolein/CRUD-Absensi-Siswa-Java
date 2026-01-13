package view;

import controller.LoginController;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame{
    JTextField tfUser;
    JPasswordField tfPass;
    LoginController controller = new LoginController();

    public LoginFrame(){
        setTitle("Login");
        setSize(350, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3,2,5,5));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        tfUser = new JTextField();
        tfPass = new JPasswordField();

        JButton btnLogin = new JButton("Login");
        
        panel.add(new JLabel("Username"));
        panel.add(tfUser);
        panel.add(new JLabel("Password"));
        panel.add(tfPass);
        panel.add(new JLabel());
        panel.add(btnLogin);

        add(panel);

        btnLogin.addActionListener(e -> {
            boolean sukses = controller.login(
                tfUser.getText(),
                new String(tfPass.getPassword())
            );

            if (sukses) {
                JOptionPane.showMessageDialog(this, "Login Berhasil");
                new MainFrame().setVisible(true);
                dispose();
            } else{
                JOptionPane.showMessageDialog(this, "Login Gagal");
            }
        });
    }
}
