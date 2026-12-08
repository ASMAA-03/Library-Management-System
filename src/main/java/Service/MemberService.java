package Service;

import Model.Member;

import java.util.HashMap;
import java.util.Map;

public class MemberService {

    HashMap<Integer,Member> memberHashMap = new HashMap<>();
    private int memberID =0;

    public MemberService(){

    }
    public MemberService(BookService bookService){

    }

    public void addNewMember(Member member){
        memberID++;
        member.setId(memberID);
        memberHashMap.put(memberID,member);
        System.out.println(memberHashMap.get(memberID).getMemberName()+"  Added Successfully ");
    }

    public void removeMember(int id){
        if(memberHashMap.containsKey(id)){
            memberHashMap.remove(id);
            System.out.println("DELETED successfully");
        }else {
            System.out.println("Member Does NOT EXIST");
        }

    }

    public void displayAllMember(){
       for(Map.Entry<Integer,Member> mapEntryIterate : memberHashMap.entrySet()){
           System.out.println(mapEntryIterate.getValue().getMemberName());
       }
    }

    public Member searchByID(int id){
        if(memberHashMap.containsKey(id)){
            System.out.println(memberHashMap.get(id).getMemberName());
            return memberHashMap.get(id);
        }else{
            System.out.println("Does NOT Exist");
            return null;
        }
    }


}
