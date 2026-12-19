package library.Service;
import Model.Member;
import Service.MemberService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class MemberServiceTest {
    MemberService memberService;
    Member member;
    ByteArrayOutputStream outputStream;
    PrintStream printStream;

    @BeforeEach
    void setUp(){
        member = new Member("Asma");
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
    void testAddMember() throws SQLException {
        memberService.addNewMember(member);
        assertNotNull(memberService.searchByID(1));
    }


    @Test
    void testRemoveMember() throws SQLException {
        memberService.addNewMember(member);
        memberService.removeMember(1);
        assertNull(memberService.searchByID(1));
    }

    @Test
    void testNonExisting() throws SQLException {
        memberService.removeMember(1);
        assertNull(memberService.searchByID(1));
    }

    @Test
    void testDisplayMembers() throws SQLException {
        memberService.addNewMember(member);
        memberService.displayAllMember();
        String result = outputStream.toString();
        assertTrue(result.contains("Asma"));
    }

    @Test
    void testDisplayNonExistingMember() throws SQLException {
        memberService.displayAllMember();
        String result = outputStream.toString();
        assertTrue(result.isEmpty());
    }

    @Test
    void testSearchExistingMember() throws SQLException {
        memberService.addNewMember(member);
        assertEquals("Asma" ,memberService.searchByID(1).getMemberName());
    }

    @Test
    void testSearchNonExistingMember() throws SQLException {
        assertNull(memberService.searchByID(2));
    }

    @Test
    void testAddMultipleMembers() throws SQLException {
        memberService.addNewMember(member);
        Member member2 = new Member("Kafka");
        memberService.addNewMember(member2);
        assertEquals("Asma" ,memberService.searchByID(1).getMemberName());
        assertEquals("Kafka",memberService.searchByID(2).getMemberName());
    }
    @Test
    void testRemoveOneMember() throws SQLException {
        memberService.addNewMember(member);
        Member member2 = new Member("Kafka");
        memberService.addNewMember(member2);
        memberService.removeMember(1);
        assertEquals("Kafka",memberService.searchByID(2).getMemberName());
        assertNull(memberService.searchByID(1));
    }

}
