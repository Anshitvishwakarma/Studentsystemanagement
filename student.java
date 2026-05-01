
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class Student {
    private static final String url = "jdbc:mysql://localhost:3306/hospital";
    private static final String username = "root";
    private static final String password = "anshit@123";

    static LinkedList<Student> list = new LinkedList<>();

    Student(String id, String name, String addss, String college) {
        this.id = id;
        this.name = name;
        this.addss = addss;
    }

    Student(String id, String name, String addss) {
        this.id = id;
        this.name = name;
        this.addss = addss;
    }

    String name;
    String id;
    String addss;
    final static String college = "BANSAL COLLEGE OF ENGINEERING";

    public static void addstudent(Connection con) throws Exception {
        Scanner sc = new Scanner(System.in);
        String query = "insert into stu(id,name,address,college)values(?,?,?,?)";
        PreparedStatement addpre = con.prepareStatement(query);

        File f = new File("Anshit.txt");
        f.createNewFile();
        while (true) {

            System.out.println("Enter ID:");
            String id = sc.nextLine();

            System.out.println("Enter Name:");
            String name = sc.nextLine();

            System.out.println("Enter Address:");
            String addss = sc.nextLine();

            addpre.setString(1, id);
            addpre.setString(2, name);
            addpre.setString(3, addss);
            addpre.setString(4, college);
            addpre.addBatch();

            FileWriter w = new FileWriter("Anshit.txt", true);
            w.write("ID = " + id + " NAME =  " + name + "  ADDRESS = " + addss + "\n");
            w.close();

            Student s = new Student(id, name, addss);
            list.add(s);
            System.out.println(" are you added more students  N/Y");
            String ch = sc.next();

            if (ch.toUpperCase().equals("N")) {
                break;
            }
        }
        int arr[] = addpre.executeBatch();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                System.out.println("Student Added");
            } else {
                System.out.println("not added student :");
            }

        }

    }

    public static void displaystudents(Connection con) throws Exception {
        String query = "select * from stu ";
        PreparedStatement prepared = con.prepareStatement(query);
        ResultSet result = prepared.executeQuery();
        if(result.next()){
        do{
            System.out.print("ID = " + result.getInt("id") + " -");
            System.out.print("NAME = " + result.getString("name") + "- ");
            System.out.print("ADDRESS = " + result.getString("address") + "- ");
            System.out.print("COLLEGE = " + result.getString("college") + "- ");

            System.out.println();

             
        }while(result.next());
        
        }else{
            System.out.println("no avalible student");
        }
        
    
       
        
        /*
         * try { data read from file
         * BufferedReader file = new BufferedReader(new FileReader("Anshit.txt"));
         * String l;
         * while ((l = file.readLine()) != null) {
         * System.out.println(l);
         * }
         * System.out.println("display all studens:");
         * file.close();
         * } catch (Exception e) {
         * System.out.println("file is null");
         * }
         */
    }

    public static void main(String[] args) throws Exception {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");// conector java with sql
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            Connection connect = DriverManager.getConnection(url, username, password);

            // String quers="DELETE FROM emp where id=?";//delet

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("===== Student Management System =====");
                System.out.println("1. Add Student  ");
                System.out.println("2. Display All Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");
                System.out.println("ENTER YOUR CHOICE ::");
                int choose = sc.nextInt();

                switch (choose) {

                    case 1:

                        addstudent(connect);

                        break;

                    case 2:

                        displaystudents(connect);

                        break;

                    case 3:
                        searchstudent(connect);
                        break;

                    case 4:
                        updatestudent(connect);
                        break;

                    case 5:
                        deletestudent(connect);
                        break;

                    case 6:
                        exitprogram();
                        break;
                    default:
                        System.out.println("Invalid choice! Try again");

                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void searchstudent(Connection con) throws SQLException {

        Scanner sc = new Scanner(System.in);
        String query = "select *from stu where id=?";
        PreparedStatement preapared = con.prepareStatement(query);
        System.out.println("ENTER STUDENT ID");
        String Id = sc.nextLine().trim();
        preapared.setString(1, Id);
        ResultSet resultSet = preapared.executeQuery();
        if (resultSet.next()) {
            System.out.print("ID = " + resultSet.getInt("id") + " -");
            System.out.print("NAME = " + resultSet.getString("name") + "- ");
            System.out.print("ADDRESS = " + resultSet.getString("address") + "- ");
            System.out.print("COLLEGE = " + resultSet.getString("college") + "- ");

            System.out.println();
        } else {
            System.out.println("student ID invalid");
        }

        // file from search
        /*
         * try {
         * BufferedReader file = new BufferedReader(new FileReader("Anshit.txt"));
         * String l;
         * boolean found = false;
         * System.out.println("ENTER STUDENT ID");
         * String ID = sc.nextLine().trim();
         * while ((l = file.readLine()) != null) {
         * 
         * if (l.contains(ID)) {
         * 
         * System.out.println(l);
         * found = true;
         * break;
         * }
         * }
         * file.close();
         * if (!found) {
         * System.out.println("Invali Id");
         * 
         * }
         * } catch (Exception e) {
         * System.out.println("file is null !!");
         * }
         */
    }

    public static void updatestudent(Connection con) throws Exception {
        try {
            Scanner sc = new Scanner(System.in);
            String query = "update stu set  id=? ,name=?,address=?where id=?";

            PreparedStatement preapared = con.prepareStatement(query);

            System.out.println("ENTER STUDENT ID");
            String id = sc.nextLine().trim();
            preapared.setString(4, id);
            System.out.println("ENTER  new STUDENT ID");
            String Id = sc.nextLine().trim();

            System.out.print("Enter new Name: ");
            String name = sc.nextLine();

            System.out.print("Enter new Address: ");
            String address = sc.nextLine();

            preapared.setString(1, Id);
            preapared.setString(2, name);
            preapared.setString(3, address);
            int result = preapared.executeUpdate();
            if (result > 0) {
                System.out.println("update successfull");
            } else {
                System.out.println("not update in valid id ");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deletestudent(Connection con) throws Exception {
        try {
            Scanner sc = new Scanner(System.in);
            String query = "delete from stu where id=?";

            PreparedStatement preapared = con.prepareStatement(query);

            System.out.println("ENTER STUDENT ID");
            String id = sc.nextLine().trim();
            preapared.setString(1, id);
            int result = preapared.executeUpdate();
             if (result > 0) {
                System.out.println("delete  successfull");
            } else {
                System.out.println("not delete  invalid id ");
            }

          /*   File file = new File("Anshit.txt");
            File tempFile = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(file));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            System.out.print("Enter ID to delete: ");
            String ID = sc.nextLine().trim();

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {

                // 👉 match "ID = 101"
                if (line.contains("ID = " + ID)) {
                    found = true;
                    continue; // skip = delete
                }

                bw.write(line);
                bw.newLine();
            }

            br.close();
            bw.close();

            file.delete();
            tempFile.renameTo(file);

            if (found) {
                System.out.println("✅ Student deleted successfully");
            } else {
                System.out.println("❌ ID not found");
            }
*/
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void exitprogram() {
        System.out.println("thankyou !!!Exit ");
    }

}

