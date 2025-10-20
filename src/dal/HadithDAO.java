package dal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import to.HadithTO;
public class HadithDAO implements IDAL{
	
private Connection con;
	
	public HadithDAO() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/mysql?useSSL=false";
		String user = "root";
		String password = "";
		con = DriverManager.getConnection(url, user, password);
	}
	
	public HadithDAO(Connection con) {
		this.con = con;
	}
	
	
	
	//@Author Awais Shahid
	@Override
	public void insert(String book, int num_Hadith, String matn, String sanad, int sanad_length) {
		HadithTO Hadith = new HadithTO(book, num_Hadith, matn, sanad, sanad_length);
		try {     
	         String insertQuery = "INSERT INTO test_data (Book, Num_hadith, Matn, Sanad, Sanad_Length) VALUES (?, ?, ?, ?, ?)"; 
	         PreparedStatement stmt = con.prepareStatement(insertQuery);
	         
	         stmt.setString(1,Hadith.getBook());
	         stmt.setInt(2, Hadith.getNum_Hadith());
	         stmt.setString(3,Hadith.getMatn());
	         stmt.setString(4, Hadith.getSanad());
	         stmt.setInt(5, Hadith.getSanad_Length());
	         
	         //execute the query
	         int rowsInserted = stmt.executeUpdate();
	         System.out.println(rowsInserted + " row(s) inserted.");
	         
	         //close the resources
	         stmt.close();
	         //con.close();
	      } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}
	//@Author basit saeed 
	@Override
			public void read() {
				HadithTO Hadith = new HadithTO("test1", 2000, "test1","test1",1);
				
			try {	
				String sql = "SELECT * FROM test_data";
		         PreparedStatement stmt = con.prepareStatement(sql);

		         ResultSet rs = stmt.executeQuery();

		         while (rs.next()) {
		            Hadith.setBook(rs.getString("Book"));
		            Hadith.setNum_Hadith(rs.getInt("Num_Hadith"));
		            Hadith.setMatn(rs.getString("Matn"));
		            Hadith.setSanad(rs.getString("Sanad"));
		            Hadith.setSanad_Length(rs.getInt("Sanad_Length"));           
		            Hadith.printHadith();
		         }
	    
		    //close the resources
		    stmt.close();
		    //con.close();
		 } catch (SQLException e) {
		    System.out.println("SQL Exception: " + e.getMessage());
		 }
		}
	
	//@Author basit saeed 
		@Override
				public HadithTO readOne(String book, int hadith_num) {
					HadithTO Hadith = new HadithTO("0", 0, "0","0",0);
					
				try {	
					String sql = "SELECT * FROM test_data where Book=? AND Num_hadith=?";
			         PreparedStatement stmt = con.prepareStatement(sql);
			         stmt.setString(1,book);
			         stmt.setInt(2, hadith_num);
			         ResultSet rs = stmt.executeQuery();

			         while (rs.next()) {
			            Hadith.setBook(rs.getString("Book"));
			            Hadith.setNum_Hadith(rs.getInt("Num_Hadith"));
			            Hadith.setMatn(rs.getString("Matn"));
			            Hadith.setSanad(rs.getString("Sanad"));
			            Hadith.setSanad_Length(rs.getInt("Sanad_Length"));           
			            Hadith.printHadith();
			         }
		    
			    //close the resources
			    stmt.close();
			    //con.close();
			 } catch (SQLException e) {
			    System.out.println("SQL Exception: " + e.getMessage());
			 }
				return Hadith;
			}
	
	
	
	
	
	
	//@Author basit saeed
	@Override
	public HadithTO update(int Sanad_Length,String book, int Num_hadith) {
		HadithTO Hadith = new HadithTO("test1", 2000, "test1","test1",1);
	try {	
    String updateQuery = "UPDATE test_data SET Sanad_Length = ? WHERE Num_hadith = ? AND book = ?";
    PreparedStatement stmt = con.prepareStatement(updateQuery);
    
    stmt.setInt(1,Sanad_Length);
    stmt.setInt(2, Num_hadith);
    stmt.setString(3,book);
    int rowsUpdated = stmt.executeUpdate();
    System.out.println(rowsUpdated + " row(s) updated.");
    
 
    
    //close the resources
    stmt.close();
    //con.close();
 } catch (SQLException e) {
    System.out.println("SQL Exception: " + e.getMessage());
 }
	return Hadith;
}
	
    //@author abrar hameed
    @Override
        public void delete(int Num_hadith, String book) {
            HadithTO Hadith = new HadithTO("جامع الترمذي", 4000, "test1","test1",2);
        try {    
            String deleteQuery = "DELETE FROM test_data WHERE Num_hadith = ? AND book=?"; //replace mytable and id with your table and column names
             PreparedStatement stmt = con.prepareStatement(deleteQuery);
             
             stmt.setInt(1, Num_hadith);
             stmt.setString(2, book);
             //execute the query
             int rowsDeleted = stmt.executeUpdate();
             System.out.println(rowsDeleted + " row(s) deleted.");
        
        //close the resources
        stmt.close();
        //con.close();
     } catch (SQLException e) {
        System.out.println("SQL Exception: " + e.getMessage());
     }
    }
	
    public ArrayList<String> directlyNarrateTo(String Narrator) {
    	
    	
    	
        List<String[]> sanads = new ArrayList<>();
        
        ArrayList<String> output = new ArrayList<>();
        
        try {
            String sql = "SELECT Sanad FROM test_data";
            PreparedStatement stmt = con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String sanadStr = rs.getString("Sanad");
                String[] sanadArr = sanadStr.split(",\\s*");
                sanads.add(sanadArr);
            }
        
            //close the resources
            stmt.close();
            //con.close();
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }
        

for (String[] array : sanads) {
    
    	for(int i=1;i<array.length;i++)
    	{
    		if(array[i].equals(Narrator))
    		{
    			System.out.print(array[i-1]);
    			System.out.print(", ");
    			output.add(array[i-1]);
    		}
    	}
        
   
}
        
        return output;
    }
    
public ArrayList<String> directlyNarrateFrom(String Narrator) {
    	
    	
    	
        List<String[]> sanads = new ArrayList<>();
        ArrayList<String> output = new ArrayList<>();
        try {
            String sql = "SELECT Sanad FROM test_data";
            PreparedStatement stmt = con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String sanadStr = rs.getString("Sanad");
                String[] sanadArr = sanadStr.split(",\\s*");
                sanads.add(sanadArr);
            }
        
            //close the resources
            stmt.close();
            //con.close();
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }
        

for (String[] array : sanads) {
    
    	for(int i=0;i<array.length-1;i++)
    	{
    		if(array[i].equals(Narrator))
    		{
    			System.out.print(array[i+1]);
    			System.out.print(", ");
    			output.add(array[i-1]);
    		}
    	}
        
   
}
        
        return output;
    }
    

public ArrayList<String> ListNarratorUnique(String Book) {
	
	
	
	ArrayList<String> narrator = new ArrayList<>();
    try {
        String sql = "SELECT Sanad FROM test_data where Book=?";
        PreparedStatement stmt = con.prepareStatement(sql);
        
        stmt.setString(1, Book);
        ResultSet rs = stmt.executeQuery();
        
        
        while (rs.next()) {
            String sanadStr = rs.getString("Sanad");
 
            
            String[] sanadArr = sanadStr.split(",\\s*");
            	
            System.out.print(sanadArr.length);
            for(int i=0;i<sanadArr.length;i++)
            {
            	narrator.add(sanadArr[i]);
            	System.out.print(sanadArr[i]);
            }
            //sanads.add(sanadArr);
        }
    
        //close the resources
        stmt.close();
        //con.close();
    } catch (SQLException e) {
        System.out.println("SQL Exception: " + e.getMessage());
    }
    
    HashSet<String> set = new HashSet<>(narrator);
    narrator.clear();
    narrator.addAll(set);


	for(int i=0;i<narrator.size();i++)
	{
		
			System.out.print(narrator.get(i));
			System.out.print(", ");
		
	}
    
    
    return narrator;
}

    
    
    
    
    

}
