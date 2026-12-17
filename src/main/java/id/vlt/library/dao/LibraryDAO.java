package id.vlt.library.dao;
import java.sql.*; import java.time.LocalDate; import java.util.*;
import id.vlt.library.config.DB;
public class LibraryDAO {
 public Object[][] rows(String sql)throws SQLException{
  try(Connection c=DB.get();Statement s=c.createStatement();ResultSet r=s.executeQuery(sql)){
   int n=r.getMetaData().getColumnCount();List<Object[]> out=new ArrayList<>();
   while(r.next()){Object[] a=new Object[n];for(int i=0;i<n;i++)a[i]=r.getObject(i+1);out.add(a);}
   return out.toArray(new Object[0][]);
  }
 }
 public void addBook(String k,String j,String p,int s)throws SQLException{
  try(Connection c=DB.get();PreparedStatement q=c.prepareStatement("INSERT INTO buku VALUES(?,?,?,?)")){
   q.setString(1,k);q.setString(2,j);q.setString(3,p);q.setInt(4,s);q.executeUpdate();
  }
 }
 public void addMember(String nim,String nama,String prodi)throws SQLException{
  try(Connection c=DB.get();PreparedStatement q=c.prepareStatement("INSERT INTO anggota(nim,nama_anggota,program_studi,status) VALUES(?,?,?,'Aktif')")){
   q.setString(1,nim);q.setString(2,nama);q.setString(3,prodi);q.executeUpdate();
  }
 }
 public void borrow(String id,String nim,String kode,LocalDate pinjam,LocalDate tempo)throws SQLException{
  try(Connection c=DB.get()){c.setAutoCommit(false);
   try(PreparedStatement q=c.prepareStatement("SELECT stok FROM buku WHERE kode_buku=? FOR UPDATE")){q.setString(1,kode);try(ResultSet r=q.executeQuery()){if(!r.next()||r.getInt(1)<1)throw new SQLException("Stok tidak tersedia");}}
   try(PreparedStatement q=c.prepareStatement("INSERT INTO peminjaman(id_transaksi,nim,kode_buku,tgl_pinjam,tgl_jatuh_tempo,status,denda) VALUES(?,?,?,?,?,'Dipinjam',0)")){
    q.setString(1,id);q.setString(2,nim);q.setString(3,kode);q.setDate(4,Date.valueOf(pinjam));q.setDate(5,Date.valueOf(tempo));q.executeUpdate();}
   try(PreparedStatement q=c.prepareStatement("UPDATE buku SET stok=stok-1 WHERE kode_buku=?")){q.setString(1,kode);q.executeUpdate();}c.commit();
  }
 }
 public void returnBook(String id,LocalDate kembali,int denda)throws SQLException{
  try(Connection c=DB.get()){c.setAutoCommit(false);String kode;
   try(PreparedStatement q=c.prepareStatement("SELECT kode_buku FROM peminjaman WHERE id_transaksi=? AND status='Dipinjam' FOR UPDATE")){q.setString(1,id);try(ResultSet r=q.executeQuery()){if(!r.next())throw new SQLException("Transaksi aktif tidak ditemukan");kode=r.getString(1);}}
   try(PreparedStatement q=c.prepareStatement("UPDATE peminjaman SET status='Dikembalikan',tgl_kembali=?,denda=? WHERE id_transaksi=?")){q.setDate(1,Date.valueOf(kembali));q.setInt(2,denda);q.setString(3,id);q.executeUpdate();}
   try(PreparedStatement q=c.prepareStatement("UPDATE buku SET stok=stok+1 WHERE kode_buku=?")){q.setString(1,kode);q.executeUpdate();}c.commit();
  }
 }
}