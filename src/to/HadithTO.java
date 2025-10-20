package to;

public class HadithTO {
	
	private String book;
	private int Num_Hadith;
	private String Matn;
	private String Sanad;
	private int Sanad_Length;
	public HadithTO(String book, int num_Hadith, String matn, String sanad, int sanad_Length) {
		super();
		this.book = book;
		Num_Hadith = num_Hadith;
		Matn = matn;
		Sanad = sanad;
		Sanad_Length = sanad_Length;
	}
	public String getBook() {
		return book;
	}
	public void setBook(String book) {
		this.book = book;
	}
	public int getNum_Hadith() {
		return Num_Hadith;
	}
	public void setNum_Hadith(int num_Hadith) {
		Num_Hadith = num_Hadith;
	}
	public String getMatn() {
		return Matn;
	}
	public void setMatn(String matn) {
		Matn = matn;
	}
	public String getSanad() {
		return Sanad;
	}
	public void setSanad(String sanad) {
		Sanad = sanad;
	}
	public int getSanad_Length() {
		return Sanad_Length;
	}
	public void printHadith()
	{
		 System.out.println("Book " + book + ", Num_Hadith " + Num_Hadith + ", Matn: " + Matn + ", Sanad: " + Sanad +", Sanad_Length: " + Sanad_Length );
	}
	public void setSanad_Length(int sanad_Length) {
		Sanad_Length = sanad_Length;
	}
}
