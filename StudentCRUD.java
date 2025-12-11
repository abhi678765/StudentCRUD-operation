import java.sql.*;
import java.util.Scanner;

public class StudentCRUD {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/stuentdb",
                "postgres",
                "abhi"
            );

            while(true){
                System.out.println("\n===== STUDENT MENU =====");
                System.out.println("1. Insert Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch(ch){
                    case 1:
                        System.out.print("Enter Name: ");
                        String nm = sc.next();
                        System.out.print("Enter Age: ");
                        int ag = sc.nextInt();
                        PreparedStatement ps = con.prepareStatement("INSERT INTO students(name, age) VALUES (?,?)");
                        ps.setString(1, nm);
                        ps.setInt(2, ag);
                        ps.executeUpdate();
                        System.out.println("Student Inserted!");
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM students");
                        while(rs.next()){
                            System.out.println(rs.getInt(1)+"  "+rs.getString(2)+"  "+rs.getInt(3));
                        }
                        break;

                    case 3:
                        System.out.print("Enter ID to update: ");
                        int uid = sc.nextInt();
                        System.out.print("Enter new Name: ");
                        String uname = sc.next();
                        PreparedStatement ps2 = con.prepareStatement("UPDATE students SET name=? WHERE id=?");
                        ps2.setString(1, uname);
                        ps2.setInt(2, uid);
                        ps2.executeUpdate();
                        System.out.println("Student Updated!");
                        break;

                    case 4:
                        System.out.print("Enter ID to delete: ");
                        int did = sc.nextInt();
                        PreparedStatement ps3 = con.prepareStatement("DELETE FROM students WHERE id=?");
                        ps3.setInt(1, did);
                        ps3.executeUpdate();
                        System.out.println("Student Deleted!");
                        break;

                    case 5:
                        System.out.println("Goodbye!");
                        System.exit(0);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}




/*C:\Users\Dell\Desktop\jdbc>javac -cp ".;lib\postgresql-42.7.7.jar" StudentCRUD.java

C:\Users\Dell\Desktop\jdbc>java -cp ".;lib\postgresql-42.7.7.jar" StudentCRUD
*/