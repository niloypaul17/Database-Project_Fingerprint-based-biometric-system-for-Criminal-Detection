import java.sql.*;
public class table02{
    public static void main(String[] args){
        Connection con = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = ("jdbc:mysql://localhost:3306/fingerprint");
            String username = "root";
            String password = "";
            con = DriverManager.getConnection(url,username,password);
            if(con !=null){
                System.out.println("Connected");
            }else{
                System.out.println("Not Connected");
            }
            Statement st= con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM table02");
            while(rs.next()){
                System.out.println("Fingerprint_Id "+rs.getInt(1)
                +" Type : "+rs.getString(2)+
                " Image : "+rs.getString(3));
            }
        } catch(ClassNotFoundException | SQLException e){
                 System.err.println(e);
        }
         finally{
            if(con!=null){
                try{
                    con.close();
                }catch (SQLException e){
                    System.out.println(e);
                }
            }
         }
    }
}
