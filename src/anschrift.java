package Package;

public class anschrift
{
	//Deklararion der Atribute
		private int idA;
		private String strasse;
		private String hausnr;
		
		public anschrift(){
			
		}
		public void setidA(int pIdA){
			this.idA = pIdA;
		}
		public void setstrasse(String pStrasse){
			this.strasse = pStrasse;
		}
		public void sethausnr(String pHausnr){
			this.hausnr = pHausnr;
		}
		public int getIdR(){
			return this.getIdR();
		}
		public String getstrasse(){
			return this.getstrasse();
		}
		public String gethausnr(){
			return this.gethausnr();
		}
		
		public String toString(){
			return "idA: "+this.idA +
				"\n"+ "Strasse: "+this.strasse +
				"\n"+ "Hausnr: "+this.hausnr;
		}
}
