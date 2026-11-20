package Service;

import Model.Member;

import java.util.HashMap;
import java.util.Map;
//search member

public class MemberService {

    HashMap<Integer,Member> memberHashMap = new HashMap<>();
    int id=0;

    public void addNewMember(int id, Member member){
        memberHashMap.put(id,member);
        System.out.println("Member Added Successfully "+memberHashMap.get(id).getMemberName());
    }

    public void removeMember(int id){
        memberHashMap.remove(id);

    }

    public void displayAllMember(){

       for(Map.Entry<Integer,Member> mapEntryIterate : memberHashMap.entrySet()){
           System.out.println(mapEntryIterate.getValue().getMemberName());
       }
    }
}
