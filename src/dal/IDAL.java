package dal;

import java.util.ArrayList;
import java.util.List;

import to.HadithTO;

public interface IDAL {
	public void insert(String book, int num_Hadith, String matn, String sanad, int sanad_length);
	public void read();
	public HadithTO readOne(String book, int hadith_num);
	public void delete(int Num_hadith,String Book);
	public HadithTO update(int Sanad_Length,String book, int Num_hadith);
	public ArrayList<String> directlyNarrateTo(String Narrator);
	public ArrayList<String> directlyNarrateFrom(String Narrator);
	public ArrayList<String> ListNarratorUnique(String Book);
}