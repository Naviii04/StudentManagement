package ui;

import dao.StudentDAO;
import model.Student;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.SQLException;

public class StudentForm extends JFrame {
  private JTextField tfRoll, tfName, tfDept, tfEmail, tfPhone;
  private JTable table;
  private DefaultTableModel model;
  private final StudentDAO dao = new StudentDAO();

  public StudentForm() {
    setTitle("🎨 Student Manager (MySQL)");
    setSize(800, 600);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    JLabel bg = new JLabel(new ImageIcon("images/bg.jpg"));
    bg.setLayout(new BorderLayout(12, 12));
    setContentPane(bg);

    JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
    header.setOpaque(false);
    header.add(new JLabel(new ImageIcon("images/logo.png")));
    JLabel t = new JLabel("Student Management");
    t.setFont(new Font("SansSerif", Font.BOLD, 28));
    t.setForeground(new Color(40, 40, 70));
    header.add(t);
    bg.add(header, BorderLayout.NORTH);

    JPanel left = new JPanel(new GridBagLayout());
    left.setOpaque(false);
    GridBagConstraints g = new GridBagConstraints();
    g.insets = new Insets(8, 8, 8, 8);
    g.fill = GridBagConstraints.HORIZONTAL;
    g.gridx = 0;
    g.gridy = 0;

    tfRoll = field(left, g, "Roll No:");
    tfName = field(left, g, "Name:");
    tfDept = field(left, g, "Department:");
    tfEmail = field(left, g, "Email:");
    tfPhone = field(left, g, "Phone:");

    JPanel btns = new JPanel(new GridLayout(1, 4, 8, 8));
    btns.setOpaque(false);
    JButton add = new JButton("Add", new ImageIcon("images/add.png"));
    JButton upd = new JButton("Update", new ImageIcon("images/update.png"));
    JButton del = new JButton("Delete", new ImageIcon("images/delete.png"));
    JButton clr = new JButton("Clear");
    style(add, new Color(46, 204, 113));
    style(upd, new Color(241, 196, 15));
    style(del, new Color(231, 76, 60));
    style(clr, new Color(127, 140, 141));

    g.gridwidth = 2;
    left.add(btns, g);
    btns.add(add);
    btns.add(upd);
    btns.add(del);
    btns.add(clr);
    bg.add(left, BorderLayout.WEST);

    model = new DefaultTableModel(
        new String[] { "Roll", "Name", "Dept", "Email", "Phone" }, 0) {
      public boolean isCellEditable(int r, int c) {
        return false;
      }
    };

    table = new JTable(model);
    table.setRowHeight(28);
    table.setFont(new Font("SansSerif", Font.PLAIN, 14));
    table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
    JScrollPane sp = new JScrollPane(table);
    sp.setPreferredSize(new Dimension(500, 0));

    JPanel center = new JPanel(new BorderLayout(12, 12));
    center.setOpaque(false);
    center.add(sp, BorderLayout.CENTER);
    bg.add(center, BorderLayout.CENTER);

    JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
    footer.setOpaque(false);
    JTextField search = new JTextField();
    search.setPreferredSize(new Dimension(220, 30));
    JButton searchBtn = new JButton("Search by Roll", new ImageIcon("images/search.png"));
    style(searchBtn, new Color(52, 152, 219));
    footer.add(search);
    footer.add(searchBtn);
    bg.add(footer, BorderLayout.SOUTH);

    add.addActionListener(e -> doAdd());
    upd.addActionListener(e -> doUpdate());
    del.addActionListener(e -> doDelete());
    clr.addActionListener(e -> clear());
    searchBtn.addActionListener(e -> doSearch(search.getText().trim()));

    table.getSelectionModel().addListSelectionListener(e -> {
      int r = table.getSelectedRow();
      if (r >= 0) {
        tfRoll.setText(model.getValueAt(r, 0).toString());
        tfName.setText(model.getValueAt(r, 1).toString());
        tfDept.setText(model.getValueAt(r, 2).toString());
        tfEmail.setText(model.getValueAt(r, 3).toString());
        tfPhone.setText(model.getValueAt(r, 4).toString());
        tfRoll.setEditable(false);
      }
    });

    refresh();
  }

  private void refresh() {
    model.setRowCount(0);
    try {
      for (var s : dao.findAll())
        model.addRow(new Object[] { s.getRollNo(), s.getName(), s.getDepartment(), s.getEmail(), s.getPhone() });
    } catch (SQLException ex) {
      JOptionPane.showMessageDialog(this, "DB load failed: " + ex.getMessage());
    }
  }

  private void doAdd() {
    try {
      dao.insert(readForm());
      JOptionPane.showMessageDialog(this, "Added!");
      clear();
      refresh();
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Add failed: " + ex.getMessage());
    }
  }

  private void doUpdate() {
    try {
      if (dao.update(readForm()))
        JOptionPane.showMessageDialog(this, "Updated!");
      else
        JOptionPane.showMessageDialog(this, "No such roll!");
      clear();
      refresh();
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Update failed: " + ex.getMessage());
    }
  }

  private void doDelete() {
    try {
      int roll = Integer.parseInt(tfRoll.getText().trim());
      if (dao.delete(roll))
        JOptionPane.showMessageDialog(this, "Deleted!");
      else
        JOptionPane.showMessageDialog(this, "No such roll!");
      clear();
      refresh();
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Delete failed: " + ex.getMessage());
    }
  }

  private void doSearch(String q) {
    if (q.isEmpty()) {
      refresh();
      return;
    }
    try {
      var s = dao.findByRoll(Integer.parseInt(q));
      model.setRowCount(0);
      if (s != null) {
        model.addRow(new Object[] { s.getRollNo(), s.getName(), s.getDepartment(), s.getEmail(), s.getPhone() });
      }
    } catch (Exception ex) {
      JOptionPane.showMessageDialog(this, "Search failed: " + ex.getMessage());
    }
  }

  private model.Student readForm() {
    int roll = Integer.parseInt(tfRoll.getText().trim());
    String name = tfName.getText().trim();
    String dept = tfDept.getText().trim();
    String email = tfEmail.getText().trim();
    String phone = tfPhone.getText().trim();
    return new model.Student(roll, name, dept, email, phone);
  }

  private JTextField field(JPanel panel, GridBagConstraints g, String label) {
    JLabel l = new JLabel(label);
    l.setFont(new Font("SansSerif", Font.PLAIN, 14));
    JTextField f = new JTextField();
    f.setPreferredSize(new Dimension(200, 28));
    panel.add(l, g);
    g.gridx = 1;
    panel.add(f, g);
    g.gridx = 0;
    g.gridy++;
    return f;
  }

  private void style(JButton b, Color c) {
    b.setBackground(c);
    b.setForeground(Color.WHITE);
    b.setFocusPainted(false);
    b.setFont(new Font("SansSerif", Font.BOLD, 13));
    b.setCursor(new Cursor(Cursor.HAND_CURSOR));
  }

  private void clear() {
    tfRoll.setText("");
    tfName.setText("");
    tfDept.setText("");
    tfEmail.setText("");
    tfPhone.setText("");
    tfRoll.setEditable(true);
  }
}
