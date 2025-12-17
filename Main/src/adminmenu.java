import java.util.Scanner;

public class adminmenu {
    public static void show(User user,Scanner sc){
        System.out.println("\t\t\t\t******欢迎来到学生信息管理系统******");
        System.out.println("\t\t\t\t\t\t0、退出系统");
        System.out.println("\t\t\t\t\t\t1、用户管理模块");
        System.out.println("\t\t\t\t\t\t2、学生管理模块");
        System.out.println("\t\t\t\t\t\t3、查询学生信息模块");
        System.out.println("\t\t\t\t\t\t4、查询用户信息模块");
//        System.out.println("\t\t\t\t\t\t5、修改密码模块");
        System.out.println("\t\t\t\t*******************************");
        System.out.print("请输入你要实现的功能(0-5):");
        int choose = sc.nextInt();
        switch (choose) {
            case 1://用户管理模块
                UM.UM(sc);//未完成11111
                break;
            case 2://学生管理模块
                SM.SM(sc);//未完成11
                break;
            case 3://查询学生信息模块ok
                Searchstu.Searchstu(user, sc);
                break;
            case 4://查询用户信息模块
                Searchuser.Searchuser(user, sc);
                break;
            case 0://退出系统3222004379何佳樾
                System.out.println("感谢您的使用，下次再见~");
                System.exit(0);
            default://输入错误
                System.out.println("输入错误！请重新输入0-5之间的数字！");
                break;
        }
    }
}
