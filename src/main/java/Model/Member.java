package Model;

public class Member {

    private String memberName;
    private int id;

    public Member(){
    }

    public Member(String memberName ){
        this.memberName =memberName;
    }

     public String getMemberName(){
         return this.memberName;
    }
    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
