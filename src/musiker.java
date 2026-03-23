package Package;

public class musiker
{
//Deklararion der Atribute
	private int idM;
	private String vorname;
	private String nachname;
	private String telefonnr;
	private String geburtsdatum;
	
	public musiker(){
		
	}
	public void setidM(int pIdM){
		this.idM = pIdM;
	}
	public void setvorname(String pVorname){
		this.vorname = pVorname;
	}
	public void setnachname(String pNachname){
		this.nachname = pNachname;
	}
	public void settelefonnr(String pTelefonnr){
		this.telefonnr = pTelefonnr;
	}
	public void setgeburtsdatum(String pGeburtsdatum){
		this.geburtsdatum = pGeburtsdatum;
	}
	public int getIdM(){
		return this.getIdM();
	}
	public String getvorname(){
		return this.getvorname();
	}
	public String getnachname(){
		return this.getnachname();
	}
	public String gettelefonnr(){
		return this.gettelefonnr();
	}
	public String getgeburtsdatum(){
		return this.getgeburtsdatum();
	}
	public String toString(){
		return "idM: "+this.idM +
			"\n"+ "Vorname: "+this.vorname +
			"\n"+ "Nachname: "+this.nachname +
			"\n"+ "Telefonnr: "+this.telefonnr +
			"\n"+ "Geburtsdatum: "+this.geburtsdatum;
			
	}
}
