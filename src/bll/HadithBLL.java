package bll;

import java.sql.SQLException;

import dal.HadithDAO;
import dal.IDAL;
import to.HadithTO;

public class HadithBLL {
	
	
	
	
	
public static void main(String[] args) throws SQLException {
		
		IDAL HadithInsert= new HadithDAO();
HadithInsert.insert("جامع الترمذي", 4000, "test1","test1",2);
		HadithTO test;
		test=HadithInsert.readOne("جامع الترمذي", 4000);
		test.printHadith();
		HadithInsert.read();
		HadithInsert.directlyNarrateTo("عبد الرحمن");
		HadithInsert.directlyNarrateFrom("عبد الرحمن");
		HadithInsert.ListNarratorUnique("صحيح مسلم");
	HadithInsert.delete(4000,"جامع الترمذي");
		
	} 

}
