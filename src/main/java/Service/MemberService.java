package Service;

import DAO.MemberDAO;
import Model.Member;

import java.sql.SQLException;
import java.util.List;

public class MemberService {

    private MemberDAO memberDAO = new MemberDAO();


    public MemberService() {

    }

    public MemberService(BookService bookService) {

    }

    public void addNewMember(Member member) throws SQLException {
        memberDAO.addMember(member);
        System.out.println(member.getMemberName() + "  Added Successfully ");
    }

    public void removeMember(int id) throws SQLException {
        Member member = memberDAO.searchMember(id);
        if (member != null) {
            memberDAO.removeMember(id);
            System.out.println("DELETED successfully");
        } else {
            System.out.println("Member Does NOT EXIST");
        }

    }

    public void displayAllMember() throws SQLException {
        List<Member> members = memberDAO.displayAllMembers();
        System.out.println("Members found: " + members.size());

        for (Member member : members) {
            System.out.println(member.getId() + " - " + member.getMemberName());
        }
    }

    public Member searchByID(int id) throws SQLException {
        Member memberList = memberDAO.searchMember(id);

        if (memberList != null) {
            System.out.println(memberList.getMemberName());
            memberDAO.searchMember(id);
            return memberList;
        } else {
            System.out.println("Does NOT Exist");
            return null;
        }
    }
}