package sn.isep.util;
import java.sql.*;import java.io.InputStream;import java.util.Properties;
public final class Database {
 private static String url,user,password;
 static {try(InputStream in=Database.class.getClassLoader().getResourceAsStream("config.properties")){Properties p=new Properties();p.load(in);url=p.getProperty("db.url");user=p.getProperty("db.user");password=p.getProperty("db.password");}catch(Exception e){throw new ExceptionInInitializerError(e);}}
 private Database(){}
 public static Connection getConnection() throws SQLException{return DriverManager.getConnection(url,user,password);}
}