import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Search_uname {
    Search_uname()throws SQLException {
        Scanner sc = new Scanner(System.in);
        //1、获取Connection
        Connection conn = dbconnection.conn();
        //2、定义SQL语句
        String sql = "select * from users where username=?";//查询name
        //3、获取pstmt对象
        PreparedStatement pstmt = conn.prepareStatement(sql);
        //4、执行SQL
        System.out.print("请输入要查找的用户的用户名:");
        String username = sc.nextLine();
        pstmt.setString(1, username);
        ResultSet rs = pstmt.executeQuery();
        //5、处理结果3222004379何佳樾
        int tag1 = 0;//是否找到此用户名的标记
        System.out.println("   ID      username            role     stu_id");
        if (rs.next()) {//获取数据
            tag1++;
            System.out.printf("%4d\t\t%-15s   %-6s\t%-10s%n",
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("role"),
                    rs.getString("stu_id"));
        }
        if (tag1 == 0) {
            System.out.println("查找不到此用户！");
        }
        rs.close();
        pstmt.close();
        conn.close();
        System.out.println("查看完结果，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
    }
}
