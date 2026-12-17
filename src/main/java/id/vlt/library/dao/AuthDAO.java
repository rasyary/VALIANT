package id.vlt.library.dao;
import java.sql.*; import id.vlt.library.config.DB;
public class AuthDAO {
 public boolean login(String username,String password)throws SQLException{
  String sql="SELECT 1 FROM admin WHERE username=? AND password=?";
  try(Connection c=DB.get();PreparedStatement p=c.prepareStatement(sql)){
   p.setString(1,username);p.setString(2,password);try(ResultSet r=p.executeQuery()){return r.next();}
  }
 }
}