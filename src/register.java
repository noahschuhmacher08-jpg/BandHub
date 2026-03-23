package Package;

public class register
{
	//Deklararion der Atribute
		private int idR;
		private String name;
		private String stimme;
		
		
		public register(){
			
		}
		public void setidR(int pIdR){
			this.idR = pIdR;
		}
		public void setname(String pName){
			this.name = pName;
		}
		public void setstimme(String pStimme){
			this.stimme = pStimme;
		}
		public int getIdR(){
			return this.getIdR();
		}
		public String getname(){
			return this.getname();
		}
		public String getstimme(){
			return this.getstimme();
		}
		
		public String toString(){
			return "idR: "+this.idR +
				"\n"+ "Name: "+this.name +
				"\n"+ "Stimme: "+this.stimme;
				
				
		}
}
