package Service;

import Model.Book;
import Model.Category;
import Model.Member;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MemberService {

    HashMap<Integer,Member> memberHashMap = new HashMap<>();

    public MemberService(){

    }
    public MemberService(BookService bookService){

    }




    public void addNewMember(int id, Member member){
        memberHashMap.put(id,member);
        System.out.println(memberHashMap.get(id).getMemberName()+"  Added Successfully ");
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

    public void searchByID(int id){
        if(memberHashMap.containsKey(id)){
            System.out.println(memberHashMap.get(id).getMemberName());
        }else{
            System.out.println("Does NOT Exist");
        }
    }


}
