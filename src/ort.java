package Package;

public class ort
{
	//Deklararion der Atribute
		private int idO;
		private String name;
		private String plz;
		
		
		public ort(){
			
		}
		public void setidO(int pIdO){
			this.idO = pIdO;
		}
		public void setname(String pName){
			this.name = pName;
		}
		public void setplz(String pPlz){
			this.plz = pPlz;
		}
		public int getIdO(){
			return this.getIdO();
		}
		public String getname(){
			return this.getname();
		}
		public String getplz(){
			return this.getplz();
		}
		public String toString(){
			return "idO: "+this.idO +
				"\n"+ "Name: "+this.name +
				"\n"+ "Plz: "+this.plz;
				
		}

}
