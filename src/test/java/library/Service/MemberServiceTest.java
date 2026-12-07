package library.Service;
import Model.Member;
import Service.MemberService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class MemberServiceTest {
    MemberService memberService;
    Member member;
    ByteArrayOutputStream outputStream;
    PrintStream printStream;

    @BeforeEach
    void setUp(){
        member = new Member("Asma",1);
        memberService =new MemberService();
        outputStream = new ByteArrayOutputStream();
        printStream = System.out;
        System.setOut(new PrintStream(outputStream));
    }
    @AfterEach
    void restoreOutput() {
        System.setOut(printStream);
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
    void testDisplayMembers(){
        memberService.addNewMember(1,member);
        memberService.displayAllMember();
        String result = outputStream.toString();
        assertTrue(result.contains("Asma"));
    }

    @Test
    void testDisplayNonExistingMember(){
        memberService.displayAllMember();
        String result = outputStream.toString();
        assertTrue(result.isEmpty());
    }

    @Test
    void testSearchExistingMember(){
        memberService.addNewMember(1,member);
        assertEquals("Asma" ,memberService.searchByID(1).getMemberName());
    }

    @Test
    void testSearchNonExistingMember(){
        assertNull(memberService.searchByID(2));
    }

    @Test
    void testAddMultipleMembers(){
        memberService.addNewMember(1,member);
        Member member2 = new Member("Kafka",2);
        memberService.addNewMember(2,member2);
        assertEquals("Asma" ,memberService.searchByID(1).getMemberName());
        assertEquals("Kafka",memberService.searchByID(2).getMemberName());
    }
    @Test
    void testRemoveOneMember(){
        memberService.addNewMember(1,member);
        Member member2 = new Member("Kafka",2);
        memberService.addNewMember(2,member2);
        memberService.removeMember(1);
        assertEquals("Kafka",memberService.searchByID(2).getMemberName());
        assertNull(memberService.searchByID(1));
    }

}
