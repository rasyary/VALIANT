package id.vlt.library.view;
import javax.swing.*;import javax.swing.table.*;import java.awt.*;import java.time.*;import java.time.temporal.ChronoUnit;
import id.vlt.library.dao.LibraryDAO;import id.vlt.library.util.Style;
public class MainFrame extends JFrame{
 LibraryDAO dao=new LibraryDAO();JPanel body=new JPanel(new CardLayout());CardLayout cards=(CardLayout)body.getLayout();
 public MainFrame(){setTitle("VLT Library");setSize(1120,700);setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);
  JPanel root=new JPanel(new BorderLayout());JPanel nav=new JPanel();nav.setBackground(Style.NAV);nav.setPreferredSize(new Dimension(190,0));nav.setLayout(new BoxLayout(nav,BoxLayout.Y_AXIS));
  JLabel brand=new JLabel("  ▤ VLT Library");brand.setForeground(Color.WHITE);brand.setFont(new Font("SansSerif",Font.BOLD,18));brand.setBorder(BorderFactory.createEmptyBorder(25,8,30,5));nav.add(brand);
  addNav(nav,"Dashboard","home");addNav(nav,"Daftar Buku","books");addNav(nav,"Daftar Anggota","members");addNav(nav,"History","history");
  body.add(dashboard(),"home");body.add(tablePage("Daftar Buku",new String[]{"Kode","Judul","Pengarang","Stok"},"SELECT kode_buku,judul_buku,pengarang,stok FROM buku"),"books");
  body.add(tablePage("Daftar Anggota",new String[]{"NIM","Nama","Program Studi","Status"},"SELECT nim,nama_anggota,program_studi,status FROM anggota"),"members");
  body.add(tablePage("History Peminjaman",new String[]{"ID","NIM","Kode Buku","Tanggal Pinjam","Jatuh Tempo","Status","Denda"},"SELECT id_transaksi,nim,kode_buku,tgl_pinjam,tgl_jatuh_tempo,status,denda FROM peminjaman ORDER BY tgl_pinjam DESC"),"history");
  root.add(nav,BorderLayout.WEST);root.add(body,BorderLayout.CENTER);add(root);
 }
 void addNav(JPanel p,String label,String key){JButton b=new JButton(label);b.setMaximumSize(new Dimension(180,44));b.setForeground(Color.WHITE);b.setBackground(Style.NAV);b.setBorderPainted(false);b.setHorizontalAlignment(SwingConstants.LEFT);b.addActionListener(e->cards.show(body,key));p.add(b);}
 JPanel dashboard(){JPanel p=page("Dashboard VLT Library");JPanel grid=new JPanel(new GridLayout(1,3,15,15));grid.setOpaque(false);
  grid.add(stat("Total Buku","SELECT COUNT(*) FROM buku"));grid.add(stat("Total Anggota","SELECT COUNT(*) FROM anggota"));grid.add(stat("Peminjaman Aktif","SELECT COUNT(*) FROM peminjaman WHERE status='Dipinjam'"));p.add(grid,BorderLayout.CENTER);return p;}
 JPanel stat(String name,String sql){JPanel x=new JPanel(new BorderLayout());x.setBackground(Color.WHITE);x.setBorder(BorderFactory.createEmptyBorder(25,20,25,20));JLabel n=new JLabel(name);JLabel v=new JLabel("—");v.setFont(new Font("SansSerif",Font.BOLD,30));try{Object[][] r=dao.rows(sql);v.setText(r[0][0].toString());}catch(Exception e){}x.add(n,BorderLayout.NORTH);x.add(v,BorderLayout.CENTER);return x;}
 JPanel page(String title){JPanel p=new JPanel(new BorderLayout(12,12));p.setBackground(Style.BG);p.setBorder(BorderFactory.createEmptyBorder(25,25,25,25));p.add(Style.title(title),BorderLayout.NORTH);return p;}
 JPanel tablePage(String title,String[] cols,String sql){JPanel p=page(title);DefaultTableModel m=new DefaultTableModel(cols,0);JTable t=new JTable(m);t.setRowHeight(28);try{for(Object[] r:dao.rows(sql))m.addRow(r);}catch(Exception e){JOptionPane.showMessageDialog(this,e.getMessage());}p.add(new JScrollPane(t),BorderLayout.CENTER);return p;}
}