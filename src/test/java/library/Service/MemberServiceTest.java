package library.Service;
import Model.Member;
import Service.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class MemberServiceTest {
    MemberService memberService;
    Member member;
    ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp(){
        member = new Member("ِAsma",1);
        memberService =new MemberService();
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }


    @Test
    void testAddMember(){
         memberService.addNewMember(1,member);
         assertNotNull(memberService.searchByID(1));
    }


    @Test
    void testRemoveMember(){
        memberService.addNewMember(1,member);
        memberService.removeMember(1);
        assertNull(memberService.searchByID(1));
    }

    @Test
    void testNonExisting(){
        memberService.removeMember(1);
        assertNull(memberService.searchByID(1));
    }

    @Test
    void testDisplayBooks(){
        memberService.addNewMember(1,member);
        memberService.displayAllMember();
        String result = outputStream.toString();
        assertTrue(result.contains("Asma"));
    }


}
