package id.vlt.library.view;
import javax.swing.*;import java.awt.*;import id.vlt.library.dao.AuthDAO;import id.vlt.library.util.Style;
public class LoginFrame extends JFrame{
 public LoginFrame(){setTitle("VLT Library - Login");setSize(650,420);setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);
  JPanel root=new JPanel(new GridLayout(1,2));JPanel left=new JPanel(new GridBagLayout());left.setBackground(Style.NAV);
  JLabel brand=new JLabel("<html><center><font size='7'>▤</font><br><font size='6'>VLT Library</font><br><br>Read • Learn • Grow</center></html>");brand.setForeground(Color.WHITE);left.add(brand);
  JPanel right=new JPanel();right.setBackground(Style.BG);right.setLayout(new BoxLayout(right,BoxLayout.Y_AXIS));right.setBorder(BorderFactory.createEmptyBorder(55,45,45,45));
  JLabel title=Style.title("Login VLT Library");title.setAlignmentX(.5f);JTextField user=new JTextField();JPasswordField pass=new JPasswordField();
  user.setMaximumSize(new Dimension(300,42));pass.setMaximumSize(new Dimension(300,42));user.setBorder(BorderFactory.createTitledBorder("Username"));pass.setBorder(BorderFactory.createTitledBorder("Password"));
  JButton login=Style.button("Login");login.setAlignmentX(.5f);
  right.add(title);right.add(Box.createVerticalStrut(25));right.add(user);right.add(Box.createVerticalStrut(12));right.add(pass);right.add(Box.createVerticalStrut(18));right.add(login);
  login.addActionListener(e->{try{if(new AuthDAO().login(user.getText(),new String(pass.getPassword()))){dispose();new MainFrame().setVisible(true);}else JOptionPane.showMessageDialog(this,"Username atau password salah.");}catch(Exception ex){JOptionPane.showMessageDialog(this,"Koneksi/login gagal: "+ex.getMessage());}});
  root.add(left);root.add(right);add(root);
 }
}