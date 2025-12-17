import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SM_Input {
    SM_Input(){
        Scanner sc=new Scanner(System.in);
        Connection conn=null;
        PreparedStatement checkpstmt=null;
        PreparedStatement pstmt=null;
        ResultSet rs=null;
        try {
            //输入添加的信息
            System.out.println("请输入要添加的学生的信息");
            System.out.print("学生名字name: ");
            String name=sc.nextLine();
            System.out.print("学生学号stu_id(10位数): ");
            String stu_id=sc.nextLine();
            // 验证学号格式
            if (!stu_id.matches("\\d{10}")) {
                System.out.println("错误：学号必须是10位数字！");
                return;
            }
            // 检查学号是否已存在
            conn=dbconnection.conn();//获取Connection3222004379何佳樾
            String checkSql = "select count(*) from stus where stu_id = ?";//定义checkSQL语句
            checkpstmt = conn.prepareStatement(checkSql);//获取checkpstmt对象
            checkpstmt.setString(1, stu_id);
            rs = checkpstmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("错误：学号 " + stu_id + " 已存在！");
                return;
            }
            String gender;
            while (true) {//性别验证
                System.out.print("性别 (M/F): ");
                gender = sc.nextLine().trim().toUpperCase();
                if (gender.equals("M") || gender.equals("F")) {
                    break;
                }
                System.out.println("错误：只能输入 M 或 F！");
            }
            System.out.print("专业major: ");
            String major=sc.nextLine();
            System.out.print("班级classid: ");
            String classid=sc.nextLine();
            // 身份证输入（不显示）
            String idcard;
            while (true) {
                System.out.print("身份证号idcard (18位): ");
                idcard = sc.nextLine().trim();
                // 验证身份证格式
                if (idcard.matches("\\d{17}[0-9Xx]"))  break;
                System.out.println("错误：身份证号必须是18位！");
                System.out.print("是否重新输入? (Y/N): ");
                String retry = sc.nextLine();
                if (!retry.equalsIgnoreCase("Y")) return;
            }
            //加密身份证信息
            String idcard_encrypted=EncryptionUtil.Encrypt(idcard);//将明文身份证号加密为密文与数据库中的密文匹配
            //定义SQL语句
            String sql="insert into stus(stu_id,name,gender,major,class,idcard_encrypted) values(?,?,?,?,?,?)";
            //获取pstmt对象
            pstmt=conn.prepareStatement(sql);
            //设置参数3222004379何佳樾
            pstmt.setString(1,stu_id);
            pstmt.setString(2,name);
            pstmt.setString(3,gender);
            pstmt.setString(4,major);
            pstmt.setString(5,classid);
            pstmt.setString(6,idcard_encrypted);
            //5、执行SQL
            int count = pstmt.executeUpdate();//影响的行数，查看是否添加成功
            //6、处理结果
            if (count>0){
                System.out.println("添加成功！");
                System.out.printf("学号:" + stu_id+"\t");
                System.out.printf("姓名:" + name+"\t");
                System.out.printf("性别:" + gender+"\t");
                System.out.printf("专业:" + major+"\t");
                System.out.printf("班级:" + classid+"\t");
                System.out.println("身份证:"+idcard);
            }else System.out.println("添加失败！");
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
