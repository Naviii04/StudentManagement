package dao;

import db.DB;
import model.Student;
import java.sql.*;
import java.util.*;

public class StudentDAO {
  public List<Student> findAll() throws SQLException {
    List<Student> list = new ArrayList<>();
    try (Connection c = DB.getConnection();
        Statement s = c.createStatement();
        ResultSet rs = s.executeQuery("SELECT roll_no,name,department,email,phone FROM students ORDER BY roll_no")) {
      while (rs.next())
        list.add(map(rs));
    }
    return list;
  }

  public Student findByRoll(int roll) throws SQLException {
    try (Connection c = DB.getConnection();
        PreparedStatement p = c
            .prepareStatement("SELECT roll_no,name,department,email,phone FROM students WHERE roll_no=?")) {
      p.setInt(1, roll);
      ResultSet rs = p.executeQuery();
      return rs.next() ? map(rs) : null;
    }
  }

  public void insert(Student st) throws SQLException {
    try (Connection c = DB.getConnection();
        PreparedStatement p = c
            .prepareStatement("INSERT INTO students (roll_no,name,department,email,phone) VALUES (?,?,?,?,?)")) {
      p.setInt(1, st.getRollNo());
      p.setString(2, st.getName());
      p.setString(3, st.getDepartment());
      p.setString(4, st.getEmail());
      p.setString(5, st.getPhone());
      p.executeUpdate();
    }
  }

  public boolean update(Student st) throws SQLException {
    try (Connection c = DB.getConnection();
        PreparedStatement p = c
            .prepareStatement("UPDATE students SET name=?,department=?,email=?,phone=? WHERE roll_no=?")) {
      p.setString(1, st.getName());
      p.setString(2, st.getDepartment());
      p.setString(3, st.getEmail());
      p.setString(4, st.getPhone());
      p.setInt(5, st.getRollNo());
      return p.executeUpdate() > 0;
    }
  }

  public boolean delete(int roll) throws SQLException {
    try (Connection c = DB.getConnection();
        PreparedStatement p = c.prepareStatement("DELETE FROM students WHERE roll_no=?")) {
      p.setInt(1, roll);
      return p.executeUpdate() > 0;
    }
  }

  private Student map(ResultSet rs) throws SQLException {
    return new Student(rs.getInt("roll_no"), rs.getString("name"), rs.getString("department"), rs.getString("email"),
        rs.getString("phone"));
  }
}
