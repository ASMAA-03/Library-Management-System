package Service;

import DAO.MemberDAO;
import Model.Member;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

public class MemberService {

    HashMap<Integer,Member> memberHashMap = new HashMap<>();
    private int memberID =0;
    private MemberDAO memberDAO = new MemberDAO();

    public MemberService(){

    }
    public MemberService(BookService bookService){

    }

    public void addNewMember(Member member) throws SQLException {
        memberID++;
        member.setId(memberID);
        memberHashMap.put(memberID,member);
        memberDAO.addMember(member);
        System.out.println(memberHashMap.get(memberID).getMemberName()+"  Added Successfully ");
    }

    public void removeMember(int id) throws SQLException {
        if(memberHashMap.containsKey(id)){
            memberHashMap.remove(id);
            memberDAO.removeMember(id);
            System.out.println("DELETED successfully");
        }else {
            System.out.println("Member Does NOT EXIST");
        }

    }
    public void displayAllMember() throws SQLException {
        //i did remove list the members from the hashmap
        List<Member> members = memberDAO.displayAllMembers();
        System.out.println("Members found: " + members.size());

        for (Member member : members) {
            System.out.println(member.getId() + " - " + member.getMemberName());
        }
    }

    public Member searchByID(int id) throws SQLException {
        if(memberHashMap.containsKey(id)){
            System.out.println(memberHashMap.get(id).getMemberName());
            memberDAO.searchMember(id);
            return memberHashMap.get(id);
        }else{
            System.out.println("Does NOT Exist");
            return null;
        }
    }


}
