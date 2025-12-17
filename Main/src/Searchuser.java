import java.util.Scanner;

public class Searchuser {
    public static void Searchuser(User user,Scanner sc){
        int tag = 1;
        try{
            while (tag !=0){
                System.out.println("\t\t\t\t*************Searchuser**************");//显示菜单3222004379何佳樾
                System.out.println("\t\t\t\t\t\t  0、返回主菜单");
                System.out.println("\t\t\t\t\t\t  1、查询所有用户信息");
                System.out.println("\t\t\t\t\t\t  2、以用户名为索引");
                System.out.println("\t\t\t\t\t\t  3、以权限为索引");
                System.out.println("\t\t\t\t*******************************");
                System.out.print("请输入你要实现的功能(0-3):");
                int choose=sc.nextInt();
                sc.nextLine();//吸收前面输入的换行符
                switch (choose) {
                    case 1://查询所有信息3222004379何佳樾
                        new Searchuser_All();
                        break;
                    case 2://以用户名为索引
                        new Search_uname();
                        break;
                    case 3://以权限为索引
                        new Search_role();
                        break;
                    case 0://返回主菜单3222004379何佳樾
                        tag =0;
                        System.out.println("返回成功");
                        break;
                    default://输入错误
                        System.out.println("输入错误！请输入0-3的数字");
                        break;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
