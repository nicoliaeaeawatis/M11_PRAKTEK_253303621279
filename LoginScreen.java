import javax.swing.*;
import java.awt.*;

public class LoginScreen {

    public static void main(String[] args) {

        // Membuat JFrame
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Membuat JPanel dengan GridLayout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        // Komponen
        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField();

        JLabel lblPassword = new JLabel("Password:");
        JTextField txtPassword = new JTextField();

        JLabel lblKosong = new JLabel("");

        JButton btnLogin = new JButton("Login");

        // Menambahkan komponen ke panel
        panel.add(lblUsername);
        panel.add(txtUsername);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(lblKosong);
        panel.add(btnLogin);

        // Action Listener menggunakan Lambda
        btnLogin.addActionListener(e -> {

            // Mengambil teks dari JTextField
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            // Pengecekan login
            if (username.equals("esra") && password.equals("12345")) {
                JOptionPane.showMessageDialog(
                        null,
                        "Login Berhasil! Selamat Datang!"
                );
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Login Gagal! Periksa kembali data Anda!"
                );
            }
        });

        // Menambahkan panel ke frame
        frame.add(panel);

        // Menampilkan frame
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}