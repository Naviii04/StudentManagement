package model;

public class Student {
  private int rollNo;
  private String name, department, email, phone;

  public Student(int rollNo, String name, String department, String email, String phone) {
    this.rollNo = rollNo;
    this.name = name;
    this.department = department;
    this.email = email;
    this.phone = phone;
  }

  public int getRollNo() {
    return rollNo;
  }

  public String getName() {
    return name;
  }

  public String getDepartment() {
    return department;
  }

  public String getEmail() {
    return email;
  }

  public String getPhone() {
    return phone;
  }

  public void setName(String v) {
    name = v;
  }

  public void setDepartment(String v) {
    department = v;
  }

  public void setEmail(String v) {
    email = v;
  }

  public void setPhone(String v) {
    phone = v;
  }
}
