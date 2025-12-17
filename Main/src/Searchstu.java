import java.util.Scanner;

public class Searchstu {
    public static void Searchstu(User user,Scanner sc){
        int tag = 1;
        try{
            while (tag !=0){
                System.out.println("\t\t\t\t*************Searchstu**************");//显示菜单3222004379何佳樾
                System.out.println("\t\t\t\t\t\t  0、返回主菜单");
                System.out.println("\t\t\t\t\t\t  1、查询所有学生信息");
                System.out.println("\t\t\t\t\t\t  2、以学号为索引");
                System.out.println("\t\t\t\t\t\t  3、以姓名为索引");
                System.out.println("\t\t\t\t\t\t  4、以专业为索引");
                System.out.println("\t\t\t\t\t\t  5、以身份证为索引");
                System.out.println("\t\t\t\t\t\t  6、以专业班级号为索引");
                System.out.println("\t\t\t\t*******************************");
                System.out.print("请输入你要实现的功能(0-6):");
                int choose=sc.nextInt();
                sc.nextLine();//吸收前面输入的换行符
                switch (choose) {
                    case 1://查询所有信息3222004379何佳樾
                        new Searchstu_All();//ok
                        break;
                    case 2://以学号为索引
                        new Search_Sid();//ok
                        break;
                    case 3://以姓名为索引
                        new Search_name();//ok
                        break;
                    case 4://以专业为索引
                        new Search_major();//ok
                        break;
                    case 5://以身份证为索引
                        new Search_idcard();//ok
                        break;
                    case 6://以专业班级号为索引
                        new Search_class();//ok
                        break;
                    case 0://返回主菜单3222004379何佳樾
                        tag =0;
                        System.out.println("返回成功");
                        break;
                    default://输入错误
                        System.out.println("输入错误！请输入0-6的数字");
                        break;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
