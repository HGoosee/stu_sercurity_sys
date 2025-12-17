import java.sql.*;
import java.util.Scanner;

public class UM_Input {
    UM_Input(){
        Scanner sc=new Scanner(System.in);
        Connection conn=null;
        PreparedStatement pstmt=null;
        PreparedStatement checkpstmt=null;
        ResultSet rs=null;
        try {
            //输入添加的信息
            System.out.println("请输入要添加的用户的信息:");
            System.out.print("用户名username: ");
            String username=sc.nextLine();
             //检查用户名是否已存在
            conn=dbconnection.conn();//获取Connection3222004379何佳樾
            String checkSql = "select count(*) from users where username = ?";//定义checkSQL语句
            checkpstmt = conn.prepareStatement(checkSql);//获取checkpstmt对象
            checkpstmt.setString(1, username);
            rs = checkpstmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("错误：用户名 " + username + " 已存在！");
                return;
            }
            System.out.println("请输入密码：");
            String password=sc.nextLine();//"123456abc";// 初始化密码为123456abc
            String pw_encrypted=EncryptionUtil.Encrypt(password);//将明文密码加密为密文

            String role;
            while (true) {//权限验证
                System.out.print("用户权限(请输入admin或stu): ");
                role = sc.nextLine().trim();
                if (role.equals("admin") || role.equals("stu")) {
                    break;
                }
                System.out.println("错误：只能输入admin或stu！");
            }
            String stu_id=null;
            if(role.equals("stu")){
                System.out.print("学生学号stu_id(10位数): ");
                stu_id=sc.nextLine();
                // 验证学号格式
                if (!stu_id.matches("\\d{10}")) {
                    System.out.println("错误：学号必须是10位数字！");
                    return;
                }
                // 检查学号是否已被使用
                String checkstuSql = "select count(*) from users where stu_id = ?";//定义checkSQL语句
                PreparedStatement checkstupstmt = conn.prepareStatement(checkstuSql);//获取checkpstmt对象
                checkstupstmt.setString(1, stu_id);
                ResultSet sturs = checkstupstmt.executeQuery();
                if (sturs.next() && sturs.getInt(1) > 0) {
                    System.out.println("错误：该学号已关联其他用户！");
                    sturs.close();
                    checkstupstmt.close();
                    return;
                }
                sturs.close();
                checkstupstmt.close();
            }
            //定义SQL语句
            String sql="insert into users(username,pw_hash,role,stu_id) values(?,?,?,?)";
            //获取pstmt对象
            pstmt=conn.prepareStatement(sql);
            //设置参数3222004379何佳樾
            pstmt.setString(1,username);
            pstmt.setString(2,pw_encrypted);
            pstmt.setString(3,role);
            if(stu_id!=null){
                pstmt.setString(4,stu_id);
            }else {
                pstmt.setNull(4, Types.VARCHAR);//一个字符串类型的NULL
            }
            //5、执行SQL
            int count = pstmt.executeUpdate();//影响的行数，查看是否添加成功
            //6、处理结果
            if (count>0){
                System.out.println("添加成功！");
                System.out.printf("用户名:" + username+"\t");
                System.out.printf("权限:" + role+"\t");
                System.out.println("学号:" + stu_id);
            }else System.out.println("添加失败！");
        }catch (SQLException e){
            System.err.println("数据库错误："+e.getMessage());
        }finally {//7确保释放资源3222004379何佳樾
            try {
                if(rs!= null) rs.close();
                if(checkpstmt!=null)checkpstmt.close();
                if(pstmt!= null) pstmt.close();
                if(conn!= null) conn.close();
            } catch (SQLException e) {
                System.err.println("关闭资源时出错: " + e.getMessage());
            }
            System.out.println("随意键入任意值退出");
            sc.nextLine();//查看完结果，随意键入任意值退出
        }
    }
}
