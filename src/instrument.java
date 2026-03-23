package Package;

public class instrument
{
	//Deklararion der Atribute
		private int idI;
		private String name;
		private String groesse;
		private String hoehe;
		private String wichtigkeit;
		
	public instrument(){
		
	}
	public void setidI(int pIdI){
		this.idI = pIdI;
	}
	public void setname(String pName){
		this.name = pName;
	}
	public void setgroesse(String pGroesse){
		this.groesse = pGroesse;
	}
	public void sethoehe(String pHoehe){
		this.hoehe = pHoehe;
	}
	public void setwichtigkeit(String pWichtigkeit){
		this.wichtigkeit = pWichtigkeit;
	}
	public int getIdI(){
		return this.getIdI();
	}
	public String getname(){
		return this.getname();
	}
	public String getgroesse(){
		return this.getgroesse();
	}
	public String gethoehe(){
		return this.gethoehe();
	}
	public String getwichtigkeit(){
		return this.getwichtigkeit();
	}
	public String toString(){
		return "idI: "+this.idI +
			"\n"+ "Name: "+this.name +
			"\n"+ "Groesse: "+this.groesse +
			"\n"+ "Hoehe: "+this.hoehe +
			"\n"+ "Wichtigkeit: "+this.wichtigkeit;
			
	}
		
}
