package com.example.memberapp.repository;

import java.sql.*;
import java.util.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import com.example.memberapp.dto.RoadStatusDTO;

@Repository
public class RoadRepository {

    @Value("${road.db.path}")
    private String dbPath;

    public List<RoadStatusDTO> findAll() {

        List<RoadStatusDTO> list = new ArrayList<>();

        try {

            Connection con =
                DriverManager.getConnection(
                    "jdbc:sqlite:" + dbPath);

            Statement st = con.createStatement();

            ResultSet rs =
                st.executeQuery("SELECT * FROM road_info");

            while(rs.next()){

                RoadStatusDTO dto =
                    new RoadStatusDTO();

                dto.setRoadName(rs.getString("road"));
                dto.setPlace(rs.getString("place"));
                dto.setRegulation(rs.getString("regulation"));
                dto.setPeriod(rs.getString("period"));
                dto.setReason(rs.getString("reason"));
                dto.setNote(rs.getString("note"));

                dto.setLatitude(rs.getDouble("latitude"));
                dto.setLongitude(rs.getDouble("longitude"));
                list.add(dto);

            }

            rs.close();
            st.close();
            con.close();

        }
        catch(Exception e){
            e.printStackTrace();
        }

        return list;

    }

}