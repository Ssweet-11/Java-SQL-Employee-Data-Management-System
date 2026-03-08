/*import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;

public class EmployeeManagementSystem extends JFrame implements ActionListener {

    private Connection conn;
    private Statement stmt;

    private JTextField idField, nameField, ageField, genderField, salaryField;
    private JButton addButton, deleteButton, updateButton, searchButton, showAllButton;

    private JTextField usernameField, passwordField;
    private JButton loginButton,cancelButton;

    private JPanel mainPanel, loginPanel;


    public EmployeeManagementSystem() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=EmployeeDB", "sa", "l12345678");
            stmt = conn.createStatement();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        idField = new JTextField(20);
        nameField = new JTextField(20);
        ageField = new JTextField(20);
        genderField = new JTextField(20);
        salaryField = new JTextField(20);

        addButton = new JButton("添加");
        deleteButton = new JButton("删除");
        updateButton = new JButton("修改");
        searchButton = new JButton("查询");
        showAllButton = new JButton("显示");

        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        updateButton.addActionListener(this);
        searchButton.addActionListener(this);
        showAllButton.addActionListener(this);*/

        /*mainPanel = new JPanel(new GridLayout(6, 2));
        mainPanel.add(new JLabel("ID:"));
        mainPanel.add(idField);
        mainPanel.add(new JLabel("姓名:"));
        mainPanel.add(nameField);
        mainPanel.add(new JLabel("年龄:"));
        mainPanel.add(ageField);
        mainPanel.add(new JLabel("性别:"));
        mainPanel.add(genderField);
        mainPanel.add(new JLabel("工资:"));
        mainPanel.add(salaryField);
        mainPanel.add(addButton);
        mainPanel.add(deleteButton);
        mainPanel.add(updateButton);
        mainPanel.add(searchButton);
        mainPanel.add(showAllButton);*/



        /*mainPanel = new JPanel(new GridLayout(8, 2));
        mainPanel.add(new JLabel("ID:"));
        mainPanel.add(idField);
        mainPanel.add(new JLabel("姓名:"));
        mainPanel.add(nameField);
        mainPanel.add(new JLabel("年龄:"));
        mainPanel.add(ageField);
        mainPanel.add(new JLabel("性别:"));
        mainPanel.add(genderField);
        mainPanel.add(new JLabel("工资:"));
        mainPanel.add(salaryField);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 6));
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(showAllButton);

        mainPanel.add(buttonPanel);*/

       /* mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(5, 2));
        infoPanel.add(new JLabel("ID:"));
        infoPanel.add(idField);
        infoPanel.add(new JLabel("姓名:"));
        infoPanel.add(nameField);
        infoPanel.add(new JLabel("年龄:"));
        infoPanel.add(ageField);
        infoPanel.add(new JLabel("性别:"));
        infoPanel.add(genderField);
        infoPanel.add(new JLabel("工资:"));
        infoPanel.add(salaryField);

        mainPanel.add(infoPanel);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 5));
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(showAllButton);




        mainPanel.add(buttonPanel);


        loginPanel = new JPanel(new GridLayout(3, 2));
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        loginButton = new JButton("登录");
        loginButton.addActionListener(this);
        cancelButton = new JButton("取消");
        cancelButton.addActionListener(this);

        loginPanel.add(new JLabel("用户名:"));
        loginPanel.add(usernameField);
        loginPanel.add(new JLabel("密码:"));
        loginPanel.add(passwordField);
        loginPanel.add(loginButton);
        loginPanel.add(cancelButton);
        add(loginPanel, BorderLayout.NORTH);



        setTitle("企业员工资料管理系统");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cancelButton) {
            System.exit(0);
        } else if (e.getSource() == loginButton) {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.equals("123") && password.equals("123")) {
                JOptionPane.showMessageDialog(this, "登陆成功!");
                remove(loginPanel);
                add(mainPanel, BorderLayout.CENTER);
                revalidate();
                repaint();
            } else {
                JOptionPane.showMessageDialog(this, "登录失败，请重试！");
            }
        } else if (e.getSource() == addButton) {
            // Add functionality
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                double salary = Double.parseDouble(salaryField.getText());

                String sql = "INSERT INTO Employee VALUES (" + id + ", '" + name + "', " + age + ", '" + gender + "', " + salary + ")";
                stmt.executeUpdate(sql);

                JOptionPane.showMessageDialog(this, "员工添加成功!");

            } catch (SQLException ex) {
                ex.printStackTrace();
            }

        } else if (e.getSource() == deleteButton) {
            // Delete functionality
            try {
                int id = Integer.parseInt(idField.getText());

                String sql = "DELETE FROM Employee WHERE id = " + id;
                stmt.executeUpdate(sql);

                JOptionPane.showMessageDialog(this, "员工删除成功!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == updateButton) {


            // Update functionality
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                double salary = Double.parseDouble(salaryField.getText());

                String sql = "UPDATE Employee SET name = '" + name + "', age = " + age + ", gender = '" + gender + "', salary = " + salary + " WHERE id = " + id;
                stmt.executeUpdate(sql);

                JOptionPane.showMessageDialog(this, "员工修改成功!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == searchButton) {
            // Search functionality
            try {
                int id = Integer.parseInt(idField.getText());

                String sql = "SELECT * FROM Employee WHERE id = " + id;
                ResultSet rs = stmt.executeQuery(sql);

                if (rs.next()) {
                    nameField.setText(rs.getString("name"));
                    ageField.setText(rs.getString("age"));
                    genderField.setText(rs.getString("gender"));
                    salaryField.setText(rs.getString("salary"));
                } else {
                    JOptionPane.showMessageDialog(this, "未查询到该员工!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == showAllButton) {
            // Show all functionality
            try {
                ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");

                List<Employee> employeeList = new ArrayList<>();

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    int age = rs.getInt("age");
                    String gender = rs.getString("gender");
                    float salary = (float) rs.getDouble("salary");

                    Employee employee = new Employee(id, name, age, gender, salary);
                    employeeList.add(employee);
                }

                rs.close();

                if (employeeList.size() > 0) {
                    ShowEmployeeInfoWindow showEmployeeInfoWindow = new ShowEmployeeInfoWindow(employeeList);
                    showEmployeeInfoWindow.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "该员工表为空!", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new EmployeeManagementSystem();
    }
}*/

/*import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;

public class EmployeeManagementSystem extends JFrame implements ActionListener {

    private Connection conn;
    private Statement stmt;

    private JTextField idField, nameField, ageField, genderField, salaryField, showAllTextArea;
    private JButton addButton, deleteButton, updateButton, searchButton, showAllButton;

    private JTextField usernameField, passwordField;
    private JButton loginButton, cancelButton;

    private JPanel mainPanel, loginPanel;

    public EmployeeManagementSystem() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=EmployeeDB", "sa", "l12345678");
            stmt = conn.createStatement();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        idField = new JTextField(20);
        nameField = new JTextField(20);
        ageField = new JTextField(20);
        genderField = new JTextField(20);
        salaryField = new JTextField(20);
        showAllTextArea = new JTextField(20);
        showAllTextArea.setEditable(false);





        addButton = new JButton("添加");
        deleteButton = new JButton("删除");
        updateButton = new JButton("修改");
        searchButton = new JButton("查询");
        showAllButton = new JButton("显示");

        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        updateButton.addActionListener(this);
        searchButton.addActionListener(this);
        showAllButton.addActionListener(this);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(5, 2));
        infoPanel.add(new JLabel("ID:"));
        infoPanel.add(idField);
        infoPanel.add(new JLabel("姓名:"));
        infoPanel.add(nameField);
        infoPanel.add(new JLabel("年龄:"));
        infoPanel.add(ageField);
        infoPanel.add(new JLabel("性别:"));
        infoPanel.add(genderField);
        infoPanel.add(new JLabel("工资:"));
        infoPanel.add(salaryField);

        mainPanel.add(infoPanel);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 5));
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(showAllButton);

        mainPanel.add(buttonPanel);

        mainPanel.add(new JLabel("所有员工信息:"));
        mainPanel.add(showAllTextArea);





        loginPanel = new JPanel(new GridLayout(3, 2));
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        loginButton = new JButton("登录");
        loginButton.addActionListener(this);
        cancelButton = new JButton("取消");
        cancelButton.addActionListener(this);

        loginPanel.add(new JLabel("用户名:"));
        loginPanel.add(usernameField);
        loginPanel.add(new JLabel("密码:"));
        loginPanel.add(passwordField);
        loginPanel.add(loginButton);
        loginPanel.add(cancelButton);
        add(loginPanel, BorderLayout.NORTH);

        setTitle("企业员工资料管理系统");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cancelButton) {
            System.exit(0);
        } else if (e.getSource() == loginButton) {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.equals("123") && password.equals("123")) {
                JOptionPane.showMessageDialog(this, "登录成功!");
                remove(loginPanel);
                add(mainPanel, BorderLayout.CENTER);
                revalidate();
                repaint();
            } else {
                JOptionPane.showMessageDialog(this, "登录失败，请重试！");
            }
        } else if (e.getSource() == addButton) {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                double salary = Double.parseDouble(salaryField.getText());

                String sql = "INSERT INTO Employee VALUES (" + id + ", '" + name + "', " + age + ", '" + gender + "', " + salary + ")";
                stmt.executeUpdate(sql);

                showAll();
                JOptionPane.showMessageDialog(this, "员工添加成功!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == deleteButton) {
            try {
                int id = Integer.parseInt(idField.getText());

                String sql = "DELETE FROM Employee WHERE id = " + id;
                stmt.executeUpdate(sql);

                showAll();
                JOptionPane.showMessageDialog(this, "员工删除成功!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == updateButton) {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                double salary = Double.parseDouble(salaryField.getText());

                String sql = "UPDATE Employee SET name = '" + name + "', age = " + age + ", gender = '" + gender + "', salary = " + salary + " WHERE id = " + id;
                stmt.executeUpdate(sql);

                showAll();
                JOptionPane.showMessageDialog(this, "员工修改成功!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == searchButton) {
            try {
                int id = Integer.parseInt(idField.getText());

                String sql = "SELECT * FROM Employee WHERE id = " + id;
                ResultSet rs = stmt.executeQuery(sql);

                if (rs.next()) {
                    nameField.setText(rs.getString("name"));
                    ageField.setText(rs.getString("age"));
                    genderField.setText(rs.getString("gender"));
                    salaryField.setText(rs.getString("salary"));
                } else {
                    JOptionPane.showMessageDialog(this, "未查询到该员工!");
                }

                rs.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == showAllButton) {
            showAll();
        }
    }

    private void showAll() {
        try {
            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");
            StringBuilder sb = new StringBuilder();

            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id")).append(",");
                sb.append("姓名: ").append(rs.getString("name")).append(",");
                sb.append("年龄: ").append(rs.getInt("age")).append(",");
                sb.append("性别: ").append(rs.getString("gender")).append(",");
                sb.append("工资: ").append(rs.getFloat("salary")).append("\n");
            }

            showAllTextArea.setText(sb.toString());
            
            rs.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new EmployeeManagementSystem();
    }
}*/


import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;

public class EmployeeManagementSystem extends JFrame implements ActionListener {

    private Connection conn;// 数据库连接对象
    private Statement stmt; // SQL语句执行对象

    private JTextField idField, nameField, ageField, genderField, salaryField;// 文本框用于输入员工信息

    private JTextArea showAllTextArea;// 文本区域用于显示所有员工信息

    private JButton addButton, deleteButton, updateButton, searchButton, showAllButton;// 按钮执行相应操作


    private JTextField usernameField, passwordField;// 用户名和密码输入框

    private JButton loginButton, cancelButton; // 登录和取消按钮


    private JPanel mainPanel, loginPanel;// 主面板和登录面板

    public EmployeeManagementSystem() {
        try { // 建立数据库连接
            conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=EmployeeDB", "sa", "l12345678");
            stmt = conn.createStatement();// 创建SQL语句执行对象
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // 初始化各组件
        idField = new JTextField(20);
        nameField = new JTextField(20);
        ageField = new JTextField(20);
        genderField = new JTextField(20);
        salaryField = new JTextField(20);
        showAllTextArea = new JTextArea(10, 20);
        showAllTextArea.setEditable(false);

        addButton = new JButton("添加");
        deleteButton = new JButton("删除");
        updateButton = new JButton("修改");
        searchButton = new JButton("查询");
        showAllButton = new JButton("显示");
        // 监听按钮点击事件
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        updateButton.addActionListener(this);
        searchButton.addActionListener(this);
        showAllButton.addActionListener(this);
        // 创建主面板
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        // 创建用户信息输入面板
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(5, 2));
        infoPanel.add(new JLabel("ID:"));
        infoPanel.add(idField);
        infoPanel.add(new JLabel("姓名:"));
        infoPanel.add(nameField);
        infoPanel.add(new JLabel("年龄:"));
        infoPanel.add(ageField);
        infoPanel.add(new JLabel("性别:"));
        infoPanel.add(genderField);
        infoPanel.add(new JLabel("工资:"));
        infoPanel.add(salaryField);

        mainPanel.add(infoPanel); // 添加用户信息输入面板到主面板
        // 创建按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 5));
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(showAllButton);

        mainPanel.add(buttonPanel);// 添加按钮面板到主面板

        mainPanel.add(new JLabel("所有员工信息:"));
        JScrollPane scrollPane = new JScrollPane(showAllTextArea);
        mainPanel.add(scrollPane);

        loginPanel = new JPanel(new GridLayout(3, 2));
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        loginButton = new JButton("登录");
        loginButton.addActionListener(this);
        cancelButton = new JButton("取消");
        cancelButton.addActionListener(this);

        loginPanel.add(new JLabel("用户名:"));
        loginPanel.add(usernameField);
        loginPanel.add(new JLabel("密码:"));
        loginPanel.add(passwordField);
        loginPanel.add(loginButton);
        loginPanel.add(cancelButton);
        add(loginPanel, BorderLayout.NORTH);

        setTitle("企业员工资料管理系统");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    // 处理按钮点击事件的方法
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cancelButton) {
            System.exit(0);
        } else if (e.getSource() == loginButton) {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.equals("123") && password.equals("123")) {
                JOptionPane.showMessageDialog(this, "登录成功!");
                remove(loginPanel);
                add(mainPanel, BorderLayout.CENTER);
                revalidate();
                repaint();
            } else {
                JOptionPane.showMessageDialog(this, "登录失败，请重试！");
            }
        } else if (e.getSource() == addButton) { // 添加员工信息
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                float salary = Float.parseFloat(salaryField.getText());

                String sql = "INSERT INTO Employee VALUES (" + id + ", '" + name + "', " + age + ", '" + gender + "', " + salary + ")";
                stmt.executeUpdate(sql);

                showAll();
                JOptionPane.showMessageDialog(this, "员工添加成功!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == deleteButton) {// 删除员工信息
            try {
                int id = Integer.parseInt(idField.getText());

                String sql = "DELETE FROM Employee WHERE id = " + id;
                stmt.executeUpdate(sql);

                showAll();
                JOptionPane.showMessageDialog(this, "员工删除成功!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == updateButton) {// 修改员工信息
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String gender = genderField.getText();
                double salary = Double.parseDouble(salaryField.getText());

                String sql = "UPDATE Employee SET name = '" + name + "', age = " + age + ", gender = '" + gender + "', salary = " + salary + " WHERE id = " + id;
                stmt.executeUpdate(sql);

                showAll();
                JOptionPane.showMessageDialog(this, "员工修改成功!");
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == searchButton) {// 查询员工信息
            try {
                int id = Integer.parseInt(idField.getText());

                String sql = "SELECT * FROM Employee WHERE id = " + id;
                ResultSet rs = stmt.executeQuery(sql);

                if (rs.next()) {
                    nameField.setText(rs.getString("name"));
                    ageField.setText(rs.getString("age"));
                    genderField.setText(rs.getString("gender"));
                    salaryField.setText(rs.getString("salary"));
                } else {
                    JOptionPane.showMessageDialog(this, "未查询到该员工!");
                }

                rs.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == showAllButton) { // 显示所有员工信息
            showAll();
        }
    }
    // 查询并展示所有员工信息的方法
    private void showAll() {
        try {
            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");
            StringBuilder sb = new StringBuilder();

            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id")).append(", ");
                sb.append("姓名: ").append(rs.getString("name")).append(", ");
                sb.append("年龄: ").append(rs.getInt("age")).append(", ");
                sb.append("性别: ").append(rs.getString("gender")).append(", ");
                sb.append("工资: ").append(rs.getFloat("salary")).append("\n");
            }

            showAllTextArea.setText(sb.toString());// 将所有员工信息显示在文本区域

            rs.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new EmployeeManagementSystem();// 创建并显示员工管理系统界面
    }
}