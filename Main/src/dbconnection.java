import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbconnection {
    private static final String url="jdbc:mysql://localhost:3306/stu_security_sys?useSSL=false";//数据库
    private static final String username="root";//用户名3222004379何佳樾
    private static final String password="3222004379";//密码3222004379何佳樾

    public static Connection conn() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("databases connect fail!");
            e.printStackTrace();
        }
        return DriverManager.getConnection(url, username, password);
    }
}
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//
//public class dbconnection {
//    public static Connection com() {
//        Connection conn = null;
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            String url = "jdbc:mysql://localhost:3306/stu_security_sys?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
//            String username = "root";
//            String password = "3222004379";
//
//            conn = DriverManager.getConnection(url, username, password);
//
//        } catch (ClassNotFoundException e) {
//            System.err.println("MySQL驱动未找到！请检查：");
//            System.err.println("1. 是否添加了mysql-connector-java依赖");
//            System.err.println("2. pom.xml配置是否正确");
//            e.printStackTrace();
//        } catch (SQLException e) {
//            System.err.println("数据库连接失败！请检查：");
//            System.err.println("1. MySQL服务是否启动");
//            System.err.println("2. 数据库stu_security_sys是否存在");
//            System.err.println("3. 用户名密码是否正确");
//            e.printStackTrace();
//        }
//        return conn;
//    }
//}