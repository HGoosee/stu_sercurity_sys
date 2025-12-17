import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class UM_Delete {
    UM_Delete() {
        Scanner sc = new Scanner(System.in);
        Connection conn = null;
        PreparedStatement checkpstmt = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            //0、输入删除的信息
            System.out.print("请输入要删除的用户的用户名: ");
            String username = sc.nextLine();
            if (username.isEmpty()) {
                System.out.println("错误：用户名不能为空！");
                return;
            }
            // 检查用户名是否已存在
            conn = dbconnection.conn();//1、获取Connection3222004379何佳樾
            String checkSql = "select * from users where username = ?";//定义checkSQL语句
            checkpstmt = conn.prepareStatement(checkSql);//获取checkpstmt对象
            checkpstmt.setString(1, username);
            rs = checkpstmt.executeQuery();
            if (!rs.next()) {
                System.out.println("错误：用户名不存在！");
                return;
            }
            String role=rs.getString("role");
            String stu_id=rs.getString("stu_id");
            // 4. 显示用户信息并要求确认
            System.out.println("即将删除以下用户：");
            System.out.println("用户名:"+ username);
            System.out.println("角色:"+role);
            if(stu_id!=null){
                System.out.println("学号:"+stu_id);
            }
            System.out.print("确认删除吗？(输入DELETE确认): ");
            String confirm = sc.nextLine();
            if (!confirm.equalsIgnoreCase("DELETE")) {
                System.out.println("操作已取消");
                return;
            }
            //2、定义SQL语句
            String sql = "delete from users where username=?";
            //3、获取pstmt对象
            pstmt = conn.prepareStatement(sql);
            //4、设置参数
            pstmt.setString(1, username);
            //5、执行SQL，返回影响的行数，可以看是否删除成功3222004379何佳樾
            int count = pstmt.executeUpdate();
            //6、处理结果
            if (count > 0) {
                System.out.println("删除成功！");
            } else System.out.println("删除失败！");
        } catch (SQLException e) {
            System.err.println("数据库错误：" + e.getMessage());
        } finally {//7确保释放资源3222004379何佳樾
            try {
                if (rs != null) rs.close();
                if (checkpstmt != null) checkpstmt.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("关闭资源时出错: " + e.getMessage());
            }
            System.out.println("随意键入任意值退出");
            sc.nextLine();//查看完结果，随意键入任意值退出
        }
    }
}