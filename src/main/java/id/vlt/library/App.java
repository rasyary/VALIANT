package id.vlt.library;
import javax.swing.*; import id.vlt.library.view.LoginFrame;
public class App { public static void main(String[] args){ SwingUtilities.invokeLater(()->new LoginFrame().setVisible(true)); } }