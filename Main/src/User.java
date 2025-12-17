import com.mysql.cj.util.DnsSrv;

public class User {
    public Integer id;
    public String username;
//    public String pw_hash;//保护密码
    public String role;//admin,teacher,student
    public String stu_id;
    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public String getRole() {return role;}
    public void setRole(String role) {this.role = role;}
    public String getStu_id() {return stu_id;}
    public void setStu_id(String stu_id) {this.stu_id = stu_id;}
}
