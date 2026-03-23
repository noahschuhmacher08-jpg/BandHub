package Package;


public class Main
{
	public static void main(String[] args)
	{
		
		musiker myMusikerObject = new musiker();
		
		myMusikerObject.setidM(1);
		myMusikerObject.setvorname("Noah");
		myMusikerObject.setnachname("Schuhmacher");
		myMusikerObject.settelefonnr("12345678");
		myMusikerObject.setgeburtsdatum("1.1.2025");
		
		System.out.println(myMusikerObject.toString());
		
		instrument myInstrumentObject = new instrument();
		
		myInstrumentObject.setidI(1);
		myInstrumentObject.setname("Trompete");
		myInstrumentObject.setgroesse("30*10");
		myInstrumentObject.sethoehe("30");
		myInstrumentObject.setwichtigkeit("sehr wichtig");
		
		System.out.println(myInstrumentObject.toString());
		
		register myRegisterObject = new register();
		
		myRegisterObject.setidR(1);
		myRegisterObject.setname("Trompete/Fluegel");
		myRegisterObject.setstimme("1");
		
		System.out.println(myRegisterObject.toString());
		
		anschrift myAnschriftObject = new anschrift();
		
		myAnschriftObject.setidA(1);
		myAnschriftObject.setstrasse("Kornspeicher");
		myAnschriftObject.sethausnr("24");
		
		System.out.println(myAnschriftObject.toString());
		
		ort myOrtObject = new ort();
		
		myOrtObject.setidO(1);
		myOrtObject.setname("Willerazhofen");
		myOrtObject.setplz("88299");
		
		System.out.println(myOrtObject.toString());
	}
}
