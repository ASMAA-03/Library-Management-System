package DAO;

import Model.Member;
import database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    public void addMember(Member member) throws SQLException {

        String sql = "INSERT INTO member (Name) VALUES (?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
             ps.setString(1, member.getMemberName());
             ps.executeUpdate();
        }
    }
public void removeMember(int id) throws SQLException{
        String sql ="Delete From member Where id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)){
             ps.setInt(1,id);
             ps.executeUpdate();

        }
}

    public Member searchMember(int id) throws SQLException {

        String sql = "SELECT * FROM member WHERE ID = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Member member = new Member(rs.getString("Name"));
                member.setId(rs.getInt("ID"));
                return member;
            }
        }
        return null;
    }

    public List<Member> displayAllMembers() throws SQLException {

        String sql = "SELECT * FROM member";
        List<Member> members = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Member memberData = new Member(rs.getString("Name"));
                memberData.setId(rs.getInt("ID"));

                members.add(memberData);
            }
        }
        return members;
    }
}

