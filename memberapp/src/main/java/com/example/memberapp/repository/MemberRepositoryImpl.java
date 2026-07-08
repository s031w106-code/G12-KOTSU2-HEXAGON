package com.example.memberapp.repository;

import java.sql.*;
import java.util.*;

import org.springframework.stereotype.Repository;

import com.example.memberapp.entity.Member;
import com.example.memberapp.dto.MemberSearchCondition;

@Repository
public class MemberRepositoryImpl implements MemberRepository {

    private final String url = "jdbc:sqlite:../database/member_info.db";


    @Override
    public Member findByUsername(String username) {

         System.out.println("DB URL = " + url);
        System.out.println("username = " + username);


        String sql = "SELECT * FROM member WHERE username=?";

        try(
            Connection con = DriverManager.getConnection(url);
            PreparedStatement ps = con.prepareStatement(sql)
        ){

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Member member = new Member();

                member.setMember_id(rs.getLong("member_id"));
                member.setUsername(rs.getString("username"));
                member.setName(rs.getString("name"));
                member.setPassword_hash(rs.getString("password_hash"));
                member.setEmail(rs.getString("email"));

                return member;
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }


    @Override
    public Member findById(Long id) {

        String sql = "SELECT * FROM member WHERE member_id=?";

        try(
            Connection con = DriverManager.getConnection(url);
            PreparedStatement ps = con.prepareStatement(sql)
        ){

            ps.setLong(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Member member = new Member();

                member.setMember_id(rs.getLong("member_id"));
                member.setUsername(rs.getString("username"));
                member.setName(rs.getString("name"));
                member.setPassword_hash(rs.getString("password_hash"));
                member.setEmail(rs.getString("email"));

                return member;
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }


    @Override
    public void save(Member member) {

        String sql =
        "INSERT INTO member(username,name,password_hash,email,role,status) VALUES(?,?,?,?,?,?)";


        try(
            Connection con = DriverManager.getConnection(url);
            PreparedStatement ps = con.prepareStatement(sql)
        ){

            ps.setString(1, member.getUsername());
            ps.setString(2, member.getName());
            ps.setString(3, member.getPassword_hash());
            ps.setString(4, member.getEmail());
            ps.setString(5, member.getRole().name());     // Enum → TEXT
            ps.setString(6, member.getStatus().name());   // Enum → TEXT

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    @Override
    public void delete(Long id) {

        String sql =
        "DELETE FROM member WHERE member_id=?";


        try(
            Connection con = DriverManager.getConnection(url);
            PreparedStatement ps = con.prepareStatement(sql)
        ){

            ps.setLong(1,id);
            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }


    @Override
    public List<Member> search(MemberSearchCondition condition) {

        List<Member> list = new ArrayList<>();

        String sql = "SELECT * FROM member";


        try(
            Connection con = DriverManager.getConnection(url);
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ){

            while(rs.next()){

                Member member = new Member();

                member.setMember_id(rs.getLong("member_id"));
                member.setUsername(rs.getString("username"));
                member.setName(rs.getString("name"));
                member.setEmail(rs.getString("email"));

                list.add(member);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
}
