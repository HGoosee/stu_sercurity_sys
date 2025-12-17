import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Search_Sid {
    Search_Sid()throws SQLException {////按馆藏编号查询图书信息模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        //1、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="select * from stus where stu_id=?";//查询Sid
        //3、获取pstmt对象
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、执行SQL
        System.out.print("请输入要查找的学生的学号:");
        String stu_id = sc.nextLine();
        pstmt.setString(1,stu_id);
        ResultSet rs = pstmt.executeQuery();
        //5、处理结果3222004379何佳樾
        System.out.printf("%-12s %-8s%-6s    %-12s  %-8s \t\t%-18s%n",
                "stu_id", "name", "gender", "major", "class", "idcard");
        if(rs.next()){//获取数据
            String encryptedIdCard = rs.getString("idcard_encrypted");//获取数据库中加密的身份证
            String decryptedIdCard = EncryptionUtil.Decrypt(encryptedIdCard);//解密身份证
            System.out.printf("%-12s %-8s %-6s %-11s %-8s %-18s%n",
                    rs.getString("stu_id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getString("major"),
                    rs.getString("class"),
                    decryptedIdCard);
        }else {
            System.out.println("查找不到此学号！");
        }
        rs.close();
        pstmt.close();
        conn.close();
        System.out.println("查看完结果，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
    }
}
