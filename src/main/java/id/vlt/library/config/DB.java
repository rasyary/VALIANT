package id.vlt.library.config;
import java.sql.*;
public final class DB {
 private DB(){}
 public static Connection get() throws SQLException {
  String url=System.getenv().getOrDefault("DB_URL","jdbc:postgresql://localhost:5432/vlt_library");
  String user=System.getenv().getOrDefault("DB_USER","postgres");
  String pass=System.getenv().getOrDefault("DB_PASSWORD","postgres");
  return DriverManager.getConnection(url,user,pass);
 }
}