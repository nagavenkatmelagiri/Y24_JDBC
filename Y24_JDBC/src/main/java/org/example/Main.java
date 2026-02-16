//package org.example;
//
////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    static void main() {
//        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
//        // to see how IntelliJ IDEA suggests fixing it.
//        IO.println(String.format("Hello and welcome!"));
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            IO.println("i = " + i);
//        }
//    }
//}
package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class Main {
    public static void main(String[] args) throws Exception
    {
        String url = "jdbc:mysql://localhost:3306/myjdbc";
        String uname="root";
        String pass="Venky2005";
        int userid=7;
        String user="Varshitha";
        int empid=5506;
        String query = "INSERT INTO faculty values (?,?,?)";
        System.out.println("starting...");
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection con = DriverManager.getConnection(url, uname, pass);
             PreparedStatement st = con.prepareStatement(query)) {
            st.setInt(1, userid);
            st.setString(2, user);
            st.setInt(3, empid);
            int count = st.executeUpdate();
            System.out.println(count);
        }
    }
}