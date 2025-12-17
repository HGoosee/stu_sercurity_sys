public class Stu {//Stu类
    private String Stu_id;
    private String name;
    private String gender;
    private String major;
    private String classnum;
    private String idcard;
    public Stu(String stu_id, String name, String gender, String major, String classnum, String idcard) {
        Stu_id = stu_id;
        this.name = name;
        this.gender = gender;
        this.major = major;
        this.classnum = classnum;
        this.idcard = idcard;
    }
    public void setStu_id(String stu_id) {Stu_id = stu_id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getGender() {return gender;}
    public void setGender(String gender) {this.gender = gender;}
    public String getMajor() {return major;}
    public void setMajor(String major) {this.major = major;}
    public String getClassnum() {return classnum;}
    public void setClassnum(String classnum) {this.classnum = classnum;}
    public String getIdcard() {return idcard;}
    public void setIdcard(String idcard) {this.idcard = idcard;}
    public String getStu_id(){return Stu_id;}

}
