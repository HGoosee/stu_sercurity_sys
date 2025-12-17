import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Login {
    public static User login(String username,String password){
        try {
            //1、获取Connection
            Connection conn=dbconnection.conn();
            //2、定义SQL语句
            String sql="select * from users where username=?";
            //3、获取pstmt对象
            PreparedStatement pstmt=conn.prepareStatement(sql);
            //4、执行SQL
            pstmt.setString(1,username);
            ResultSet rs = pstmt.executeQuery();

            String EncryptedInput=EncryptionUtil.Encrypt(password);//加密输入的密码
            while (rs.next()){
                if (username.equals(rs.getString("username"))
                        &&EncryptedInput.equals(rs.getString("pw_hash"))){//存在此用户名的情况下判断密码3222004379何佳樾
                    User user=new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setRole(rs.getString("role"));
                    user.setStu_id(rs.getString("stu_id"));
                    return user;//返回user对象，方便后续各功能
                }else {
                    System.out.println("用户名或密码错误！");
                    return null;
                }
            }
            //5、关闭资源
            rs.close();
            pstmt.close();
            conn.close();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }
//    public boolean Login() throws SQLException {//登录模块3222004379何佳樾
//        Scanner sc=new Scanner(System.in);
//        boolean result=false;
//
//        String EncryptedInput=EncryptionUtil.Encrypt(password);//加密输入的密码
//
//        //1、获取Connection
//        Connection conn=dbconnection.conn();
//        //2、定义SQL语句
//        String sql="select * from users where username=?";
//        //3、获取pstmt对象
//        PreparedStatement pstmt=conn.prepareStatement(sql);
//        //4、执行SQL
//        pstmt.setString(1,username);
//        ResultSet rs = pstmt.executeQuery();
//        while (rs.next()){
//            if (username.equals(rs.getString("username"))
//                    &&EncryptedInput.equals(rs.getString("pw_hash"))){//存在此用户名的情况下判断密码3222004379何佳樾
//                result=true;
//            }
//        }
//        //5、关闭资源
//        rs.close();
//        pstmt.close();
//        conn.close();
//
//        return result;
//    }
}
