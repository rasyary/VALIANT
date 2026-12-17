package id.vlt.library.util;
import java.awt.*;import javax.swing.*;
public class Style {
 public static final Color NAV=new Color(8,48,99),BG=new Color(242,247,253),BLUE=new Color(25,89,160);
 public static JButton button(String s){JButton b=new JButton(s);b.setBackground(BLUE);b.setForeground(Color.WHITE);b.setFocusPainted(false);return b;}
 public static JLabel title(String s){JLabel l=new JLabel(s);l.setFont(new Font("SansSerif",Font.BOLD,24));l.setForeground(NAV);return l;}
}