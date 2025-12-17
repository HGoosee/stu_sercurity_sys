import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Search_role {
    Search_role()throws SQLException {
        Scanner sc = new Scanner(System.in);
        //1、获取Connection
        Connection conn = dbconnection.conn();
        //2、定义SQL语句
        String sql = "select * from users where role=?";//查询name
        //3、获取pstmt对象
        PreparedStatement pstmt = conn.prepareStatement(sql);
        System.out.println("\n=== 按权限查询用户 ===");
        System.out.println("1. admin (管理员)");
        System.out.println("2. stu (学生)");
        System.out.print("请选择权限类型 (1 或 2): ");
        int choice = sc.nextInt();
        sc.nextLine(); //消耗换行符
        String role;
        if(choice==1){
            role="admin";
        }else if (choice==2){
            role="stu";
        }else {
            System.out.println("输入错误！");
            return;
        }
        //4、执行SQL
        int count=0;
        pstmt.setString(1, role);
        ResultSet rs = pstmt.executeQuery();
        //5、处理结果3222004379何佳樾
        System.out.println("   ID      username            role     stu_id");
        while (rs.next()) {//获取数据
            count++;
            System.out.printf("%4d\t\t%-15s   %-6s\t%-10s%n",
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("role"),
                    rs.getString("stu_id"));
        }
        System.out.println("共找到"+count+"个记录");
        rs.close();
        pstmt.close();
        conn.close();
        System.out.println("查看完结果，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
    }
}
