package com.library.dao;

import com.library.config.DatabaseConnection;
import com.library.model.ComboItem;
import com.library.model.Member;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MemberDao {

    public List<Member> getAll(String keyword) throws SQLException {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members WHERE name LIKE ? OR member_code LIKE ? OR phone LIKE ? ORDER BY id DESC";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            String search = '%' + keyword + '%';
            statement.setString(1, search);
            statement.setString(2, search);
            statement.setString(3, search);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    members.add(map(resultSet));
                }
            }
        }
        return members;
    }

    public void insert(Member member) throws SQLException {
        String sql = "INSERT INTO members (member_code, name, address, phone, register_date, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            fillStatement(member, statement);
            statement.executeUpdate();
        }
    }

    public void update(Member member) throws SQLException {
        String sql = "UPDATE members SET member_code = ?, name = ?, address = ?, phone = ?, register_date = ?, status = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            fillStatement(member, statement);
            statement.setInt(7, member.getId());
            statement.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM members WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }

    public List<ComboItem> getActiveMembers() throws SQLException {
        List<ComboItem> items = new ArrayList<>();
        String sql = "SELECT id, name, member_code FROM members WHERE status = 'AKTIF' ORDER BY name";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                items.add(new ComboItem(resultSet.getInt("id"), resultSet.getString("member_code") + " - " + resultSet.getString("name")));
            }
        }
        return items;
    }

    public Member findById(int id) throws SQLException {
        String sql = "SELECT * FROM members WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return map(resultSet);
                }
                return null;
            }
        }
    }

    private void fillStatement(Member member, PreparedStatement statement) throws SQLException {
        statement.setString(1, member.getMemberCode());
        statement.setString(2, member.getName());
        statement.setString(3, member.getAddress());
        statement.setString(4, member.getPhone());
        statement.setDate(5, java.sql.Date.valueOf(member.getRegisterDate()));
        statement.setString(6, member.getStatus());
    }

    private Member map(ResultSet resultSet) throws SQLException {
        Member member = new Member();
        member.setId(resultSet.getInt("id"));
        member.setMemberCode(resultSet.getString("member_code"));
        member.setName(resultSet.getString("name"));
        member.setAddress(resultSet.getString("address"));
        member.setPhone(resultSet.getString("phone"));
        member.setRegisterDate(resultSet.getDate("register_date").toLocalDate());
        member.setStatus(resultSet.getString("status"));
        return member;
    }
}