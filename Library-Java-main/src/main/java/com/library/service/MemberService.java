package com.library.service;

import com.library.dao.MemberDao;
import com.library.model.ComboItem;
import com.library.model.Member;
import com.library.util.ValidationUtil;
import java.sql.SQLException;
import java.util.List;

public class MemberService {

    private final MemberDao memberDao = new MemberDao();

    public List<Member> getMembers(String keyword) throws SQLException {
        return memberDao.getAll(keyword == null ? "" : keyword.trim());
    }

    public List<ComboItem> getActiveMembers() throws SQLException {
        return memberDao.getActiveMembers();
    }

    public Member getMemberById(int id) throws SQLException {
        return memberDao.findById(id);
    }

    public void save(Member member) throws SQLException {
        validate(member);
        if (member.getId() == 0) {
            memberDao.insert(member);
        } else {
            memberDao.update(member);
        }
    }

    public void delete(int id) throws SQLException {
        memberDao.delete(id);
    }

    private void validate(Member member) {
        if (ValidationUtil.isBlank(member.getMemberCode()) || ValidationUtil.isBlank(member.getName())
            || ValidationUtil.isBlank(member.getAddress()) || ValidationUtil.isBlank(member.getPhone())
            || member.getRegisterDate() == null || ValidationUtil.isBlank(member.getStatus())) {
            throw new IllegalArgumentException("Semua data anggota wajib diisi.");
        }
    }
}