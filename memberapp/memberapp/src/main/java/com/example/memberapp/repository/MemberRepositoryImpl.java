package com.example.memberapp.repository;

import com.example.memberapp.dto.MemberSearchCondition;
import com.example.memberapp.entity.Member;
import com.example.memberapp.enumtype.MemberStatus;
import com.example.memberapp.enumtype.Role;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MemberRepositoryImpl implements MemberRepository {

    private final JdbcTemplate jdbcTemplate;

    public MemberRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Member findByUsername(String username) {

        List<Member> list = jdbcTemplate.query(
                "SELECT * FROM member WHERE username = ?",
                (rs, rowNum) -> {

                    Member m = new Member();

                    m.setMemberId(rs.getLong("member_id"));
                    m.setUsername(rs.getString("username"));
                    m.setName(rs.getString("name"));
                    m.setPasswordHash(rs.getString("password_hash"));
                    m.setEmail(rs.getString("email"));
                    m.setRole(Role.valueOf(rs.getString("role")));
                    m.setStatus(MemberStatus.valueOf(rs.getString("status")));

                    return m;
                },
                username
        );

        return list.isEmpty() ? null : list.get(0);
    }

    public Member findById(Long id) {

        List<Member> list = jdbcTemplate.query(
                "SELECT * FROM member WHERE member_id=?",
                (rs, rowNum) -> {

                    Member m = new Member();

                    m.setMemberId(rs.getLong("member_id"));
                    m.setUsername(rs.getString("username"));
                    m.setName(rs.getString("name"));
                    m.setPasswordHash(rs.getString("password_hash"));
                    m.setEmail(rs.getString("email"));
                    m.setRole(Role.valueOf(rs.getString("role")));
                    m.setStatus(MemberStatus.valueOf(rs.getString("status")));

                    return m;
                },
                id
        );

        return list.isEmpty() ? null : list.get(0);
    }

  
    public void save(Member member) {

        if (member.getMemberId() == null) {

            jdbcTemplate.update(
                    """
                    INSERT INTO member
                    (username,name,password_hash,email,role,status)
                    VALUES (?,?,?,?,?,?)
                    """,
                    member.getUsername(),
                    member.getName(),
                    member.getPasswordHash(),
                    member.getEmail(),
                    member.getRole().name(),
                    member.getStatus().name()
            );

        } else {

            jdbcTemplate.update(
                    """
                    UPDATE member
                    SET username=?,
                        name=?,
                        password_hash=?,
                        email=?,
                        role=?,
                        status=?
                    WHERE member_id=?
                    """,
                    member.getUsername(),
                    member.getName(),
                    member.getPasswordHash(),
                    member.getEmail(),
                    member.getRole().name(),
                    member.getStatus().name(),
                    member.getMemberId()
            );
        }
    }

    public void delete(Long id) {

        jdbcTemplate.update(
                "DELETE FROM member WHERE member_id=?",
                id
        );
    }

    public List<Member> search(MemberSearchCondition condition) {

        return jdbcTemplate.query(
                "SELECT * FROM member",
                (rs, rowNum) -> {

                    Member m = new Member();

                    m.setMemberId(rs.getLong("member_id"));
                    m.setUsername(rs.getString("username"));
                    m.setName(rs.getString("name"));
                    m.setPasswordHash(rs.getString("password_hash"));
                    m.setEmail(rs.getString("email"));
                    m.setRole(Role.valueOf(rs.getString("role")));
                    m.setStatus(MemberStatus.valueOf(rs.getString("status")));

                    return m;
                }
        );
    }
}