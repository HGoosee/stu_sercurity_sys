import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Search_name {
    Search_name()throws SQLException {
        Scanner sc=new Scanner(System.in);
        //1、获取Connection
        Connection conn=dbconnection.conn();
        //2、定义SQL语句
        String sql="select * from stus where name=?";//查询name
        //3、获取pstmt对象
        PreparedStatement pstmt=conn.prepareStatement(sql);
        //4、执行SQL
        System.out.print("请输入要查找的学生的姓名:");
        String name = sc.nextLine();
        pstmt.setString(1,name);
        ResultSet rs = pstmt.executeQuery();
        //5、处理结果3222004379何佳樾
        System.out.printf("%-12s %-8s%-6s    %-12s  %-8s \t\t%-18s%n",
                "stu_id", "name", "gender", "major", "class", "idcard");
        int count=0;
        while(rs.next()){//获取数据
            count++;
            String encryptedIdCard = rs.getString("idcard_encrypted");//获取数据库中加密的身份证
            String decryptedIdCard = EncryptionUtil.Decrypt(encryptedIdCard);//解密身份证
            System.out.printf("%-12s %-8s %-6s %-11s %-8s %-18s%n",
                    rs.getString("stu_id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getString("major"),
                    rs.getString("class"),
                    decryptedIdCard);
        }
        System.out.println("共"+count+"条记录");
        if (count ==0){
            System.out.println("查找不到此姓名的学生！");
        }
        rs.close();
        pstmt.close();
        conn.close();
        System.out.println("查看完结果，随意键入任意值退出");
        sc.nextLine();//查看完结果，随意键入任意值退出
    }
}
