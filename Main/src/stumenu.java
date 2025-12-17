import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class stumenu {
    public static void show(User user,Scanner sc){
        System.out.println("\t\t\t\t******欢迎来到学生信息管理系统******");
        System.out.println("\t\t\t\t\t\t0、退出系统");
        System.out.println("\t\t\t\t\t\t1、查看信息模块");
//        System.out.println("\t\t\t\t\t\t2、修改密码模块");
        System.out.println("\t\t\t\t*******************************");
        try {
            //1、获取Connection
            Connection conn=dbconnection.conn();
            //2、定义SQL语句
            String sql="select * from stus where Sid=?";//查询Sid
            //3、获取pstmt对象
            PreparedStatement pstmt=conn.prepareStatement(sql);
            //4、执行SQL
            String Sid = user.getStu_id();
            pstmt.setString(1,Sid);
            ResultSet rs = pstmt.executeQuery();
            System.out.println("您的信息如下为：");
            if(rs.next()){//获取数据
                System.out.printf("stu_id:"+rs.getString("Sid")+"\t");
                System.out.printf("name:"+rs.getString("name")+"\t");
                System.out.printf("gender:"+rs.getString("gender")+"\t");
                System.out.printf("major:"+rs.getString("major")+"\t");
                System.out.printf("class:"+rs.getString("class")+"\t");
                String encryptedIdCard = rs.getString("iccard_encrypted");//获取数据库中加密的身份证
                String decryptedIdCard = EncryptionUtil.Decrypt(encryptedIdCard);//解密身份证
                System.out.printf("idcard:"+decryptedIdCard);
            }
            rs.close();
            pstmt.close();
            conn.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
