import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Searchuser_All {
    Searchuser_All()throws SQLException {
        Scanner sc=new Scanner(System.in);
        //1、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="select * from users";
        //3、获取pstmt对象
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、执行SQL
        ResultSet rs = pstmt.executeQuery();
        //5、处理结果
        System.out.println("   ID      username            role     stu_id");
        while(rs.next()){//获取数据
            System.out.printf("%4d\t\t%-15s   %-6s\t%-10s%n",
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("role"),
                    rs.getString("stu_id"));
        }
        rs.close();
        pstmt.close();
        conn.close();
        System.out.println("查看完结果，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
    }
}
