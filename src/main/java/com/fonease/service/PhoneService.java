package com.fonease.service;

import java.sql.*;
import java.util.*;
import com.fonease.config.DBConfig;
import com.fonease.model.Phone;

public class PhoneService {

    public List<Phone> getAllPhones() {
        List<Phone> list = new ArrayList<>();

        try (Connection conn = DBConfig.getConnection()) {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM phones");

            while (rs.next()) {
                Phone p = new Phone();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setBrand(rs.getString("brand"));
                p.setPrice(rs.getDouble("price"));
                p.setDescription(rs.getString("description"));
                p.setStock(rs.getInt("stock"));
                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void addPhone(Phone p) {
        try (Connection conn = DBConfig.getConnection()) {
            String sql = "INSERT INTO phones(name,brand,price,description,stock) VALUES(?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setString(2, p.getBrand());
            ps.setDouble(3, p.getPrice());
            ps.setString(4, p.getDescription());
            ps.setInt(5, p.getStock());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletePhone(int id) {
        try (Connection conn = DBConfig.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM phones WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Phone> searchPhones(String query) {
        List<Phone> list = new ArrayList<>();

        try (Connection conn = DBConfig.getConnection()) {
            String sql = "SELECT * FROM phones WHERE name LIKE ? OR brand LIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + query + "%");
            ps.setString(2, "%" + query + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Phone p = new Phone();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setBrand(rs.getString("brand"));
                p.setPrice(rs.getDouble("price"));
                p.setDescription(rs.getString("description"));
                p.setStock(rs.getInt("stock"));
                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}