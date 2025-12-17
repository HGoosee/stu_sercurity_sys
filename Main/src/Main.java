import java.io.Console;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击间距中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) throws Exception {//显示主菜单页面3222004379何佳樾
        Scanner sc = new Scanner(System.in);
        System.out.println("\t\t\t\t******学生信息管理系统登陆界面******");
        System.out.print("请输入用户名username：");
        String username=sc.nextLine().trim();
        System.out.print("请输入密码password：");
        String password=sc.nextLine();
        User user = Login.login(username,password);//验证结果并返回user类展示不同菜单
        while (user!=null) {
            System.out.println("\n\n\n\n\n\n");
            switch (user.getRole()){//对不通人群展示不同菜单
                case "admin"://管理员菜单：对用户or学生增删查改
                    adminmenu.show(user,sc);
                    break;
                case "stu"://学生菜单：查看个人信息ok
                    stumenu.show(user,sc);
                    break;
            }
//            System.out.println("\t\t\t\t******欢迎来到学生信息管理系统******");
//            System.out.println("\t\t\t\t\t\t0、退出系统");
//            System.out.println("\t\t\t\t\t\t1、用户管理模块");
//            System.out.println("\t\t\t\t\t\t2、学生管理模块");
//            System.out.println("\t\t\t\t\t\t2、信息查询模块");
//            System.out.println("\t\t\t\t*******************************");
//            System.out.print("请输入你要实现的功能(0-3):");
//            int choose = sc.nextInt();
//            switch (choose) {
//                case 1://用户管理模块
//                    new UM();
//                    break;
//                case 2://学生管理模块
//                    new SM();
//                    break;
//                case 3://信息查询模块
//                    new Search();
//                    break;
//                case 0://退出系统3222004379何佳樾
//                    System.out.println("感谢您的使用，下次再见~");
//                    System.exit(0);
//                default://输入错误
//                    System.out.println("输入错误！请重新输入0-3之间的数！");
//                    break;
//            }
        }
    }
}