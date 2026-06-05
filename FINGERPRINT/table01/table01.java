import java.sql.*;
public class table01{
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
            ResultSet rs = st.executeQuery("SELECT * FROM table01");
            while(rs.next()){
                System.out.println("Criminal Id : "+rs.getString(1)
                +" Criminal_name : "+rs.getString(2)+
                " DOB : "+rs.getString(3)+
                " Age : "+rs.getString(4)+
                " Gender : "+rs.getString(5)+
                " Height : "+rs.getString(6)+
                " Nationality : "+rs.getString(7)+
                 " City : "+rs.getString(8));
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