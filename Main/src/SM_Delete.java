import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SM_Delete {
    SM_Delete(){//图书信息删除模块3222004379何佳樾
        Scanner sc=new Scanner(System.in);
        Connection conn=null;
        PreparedStatement checkpstmt=null;
        PreparedStatement pstmt=null;
        ResultSet rs=null;
        try {
            //0、输入删除的信息
            System.out.print("请输入要删除的学生的学号(10位数): ");
            String stu_id = sc.nextLine();
            // 验证学号格式
            if (!stu_id.matches("\\d{10}")) {
                System.out.println("错误：学号必须是10位数字！");
                return;
            }
            // 检查学号是否已存在
            conn = dbconnection.conn();//1、获取Connection3222004379何佳樾
            String checkSql = "select count(*) from stus where stu_id = ?";//定义checkSQL语句
            checkpstmt = conn.prepareStatement(checkSql);//获取checkpstmt对象
            checkpstmt.setString(1, stu_id);
            rs = checkpstmt.executeQuery();
            if (rs.next() && rs.getInt(1) == 0) {
                System.out.println("错误：学号不存在！");
                return;
            }
            System.out.print("确认删除吗？(输入DELETE确认): ");
            String confirm = sc.nextLine();
            if (!confirm.equalsIgnoreCase("DELETE")) {
                System.out.println("操作已取消");
                return;
            }
            //2、定义SQL语句
            String sql = "delete from stus where stu_id=?";
            //3、获取pstmt对象
            pstmt = conn.prepareStatement(sql);
            //4、设置参数
            pstmt.setString(1, stu_id);
            //5、执行SQL，返回影响的行数，可以看是否删除成功3222004379何佳樾
            int count = pstmt.executeUpdate();
            //6、处理结果
            if (count > 0) {
                System.out.println("删除成功！");
            } else System.out.println("删除失败！");
        }catch (SQLException e){
            System.err.println("数据库错误："+e.getMessage());
        }finally {//7确保释放资源3222004379何佳樾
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
