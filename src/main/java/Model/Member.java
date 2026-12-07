package Model;
//exception handling if user did not enter his name , last name , or enter special char instead or even numbers

import Service.BookService;
import Service.MemberService;

public class Member {

    private String memberName;
    private int id;
    BookService bookService = new BookService();
    MemberService memberService = new MemberService();

    public Member(){
       new MemberMenu(bookService,memberService);
    }

    public Member(String memberName , int id){
        this.memberName =memberName;
        this.id = id;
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
