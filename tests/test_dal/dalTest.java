package test_dal;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import dal.HadithDAO;
import dal.IDAL;
import to.HadithTO;
class dalTest {

	

	
	  @Test
	  
	  @DisplayName("Testing Insert Operation") void testInsert() throws
	  SQLException{ IDAL test= new HadithDAO(); HadithTO readTest;
	  test.insert("جامع الترمذي", 4000, "test1","test1",2);
	  readTest=test.readOne("جامع الترمذي", 4000); //
	  Assertions.assertEquals(readTest.getBook(),"جامع الترمذي");
	  Assertions.assertAll( () ->
	  Assertions.assertEquals(readTest.getNum_Hadith(),4000), () ->
	  Assertions.assertEquals(readTest.getBook(),"جامع الترمذي") );
	  
	  }
	 
	
	  @Test
	  
	  @DisplayName("Testing Update Operation") void testIUpdate() throws
	  SQLException{ IDAL test= new HadithDAO(); HadithTO readTest;
	  test.update(3,"صحيح مسلم", 22); readTest=test.readOne("صحيح مسلم", 22); // Assertions.assertEquals(readTest.getNum_Hadith(),"جامع الترمذي");
	  Assertions.assertAll( () ->
	  Assertions.assertEquals(readTest.getNum_Hadith(),22), () ->
	  Assertions.assertEquals(readTest.getBook(),"صحيح مسلم"), () ->
	  Assertions.assertEquals(readTest.getSanad_Length(),3) );
	  
	  }
	 
	
	  @Test 
	  @DisplayName("Testing Delete Operation") void testIDelete() throws
	  SQLException{ IDAL test= new HadithDAO(); HadithTO readTest;
	  test.delete(4000,"جامع الترمذي"); readTest=test.readOne("جامع الترمذي",
	  4000); // Assertions.assertEquals(readTest.getNum_Hadith(),"جامع الترمذي");
	  Assertions.assertAll( () ->
	  Assertions.assertNotEquals(readTest.getNum_Hadith(),4000), () ->
	  Assertions.assertNotEquals(readTest.getBook(),"جامع الترمذي"), () ->
	  Assertions.assertNotEquals(readTest.getSanad_Length(),3) );
	  
	  }
	 
	 
	@Test
	  @DisplayName("Testing Directory Narrated To Operation If False")
	  void testDirectlyNarrateTo() throws SQLException{ 
		  IDAL test= new HadithDAO();
		  
		  ArrayList<String> output = new ArrayList<>();
		  
		  Assertions.assertIterableEquals(output,test.directlyNarrateTo("Lagcall"));
			
	  }
	@Test
	@DisplayName("Testing Directory Narrated To Operation If True")
	  void testDirectlyNarrateTo2() throws SQLException{ 
		  IDAL test= new HadithDAO();
		  
		  ArrayList<String> output = new ArrayList<>();
		  
		  Assertions.assertNotEquals(output,test.directlyNarrateTo("عبد الرحمن"));
			
	  }
	 
	
	@Test
	 @DisplayName("Testing Directory Narrated From Operation If False")
	  void testDirectlyNarrateFrom() throws SQLException{ 
		  IDAL test= new HadithDAO();
		  
		  ArrayList<String> output = new ArrayList<>();
		  
		  Assertions.assertIterableEquals(output,test.directlyNarrateTo("Lagcall"));
			
	  }
	@Test
	@DisplayName("Testing Directory Narrated From Operation If True")
	  void testDirectlyNarrateFrom2() throws SQLException{ 
		  IDAL test= new HadithDAO();
		  
		  ArrayList<String> output = new ArrayList<>();
		  
		  Assertions.assertNotEquals(output,test.directlyNarrateFrom("عبد الرحمن"));
			
	  }
	


}
