import java.util.Scanner;

public class UM {
    public static  void UM(Scanner sc){
        int tag=1;
        while (tag!=0) {
            System.out.println("\n\n\n\n\t\t\t\t******欢迎来到用户管理模块******");
            System.out.println("\t\t\t\t\t  0、返回主菜单");
            System.out.println("\t\t\t\t\t  1、添加用户信息");
            System.out.println("\t\t\t\t\t  2、修改用户信息");
            System.out.println("\t\t\t\t\t  3、删除用户信息");
            System.out.println("\t\t\t\t*******************************");
            System.out.print("请输入你要实现的功能(0-3):");
            int choose = sc.nextInt();
            System.out.println("\n\n\n\n\n\n");
            switch (choose) {
                case 1://添加学生信息3222004379何佳樾
                    new UM_Input();//插入学生信息操作函数
                    break;
                case 2://修改学生信息
                    new UM_Edit();//修改学生信息操作函数
                    break;
                case 3://删除学生信息3222004379何佳樾
                    new UM_Delete();//删除学生信息操作函数
                    break;
                case 0:
                    tag = 0;
                    System.out.println("返回成功\t\t\t\t\t");
                    break;
                default://输入错误3222004379何佳樾
                    System.out.println("输入错误,请重新输入0-4的数字！");
                    break;
            }
        }
    }
}
