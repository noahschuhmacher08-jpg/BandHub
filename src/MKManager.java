package mvc;



/**
 * Controller-Klasse nach dem MVC-Prinzip.
 * Steuert die Interaktion zwischen Model (Bmirechner) und View (Main/MainWindow).
 */
public class MKManager {
    // Attribut: Referenz auf das Model (Bmirechner)
    // Das Model speichert die Daten und Logik der BMI-Berechnung    
	//Assoziation (Objekt)
	private MKrechner model;

	/* Standardkonstruktor. Initialisiert den Bmirechner selbst*/
	public MKManager(){
		this.model = new MKrechner();
	}
	
	/* Konstruktor mit Parameter (Bmirechnerobjekt)*/
	public MKManager(MKrechner pModel){
		/*Prüfe ob Bmirechner-Objekt nicht null ist!*/
		if(pModel != null ){
			/*Ja-Fall: setze/übermittle das aktuelle Objekt*/
			this.model = pModel;
		}else{
			/*Nein-Fall: Neues Bmirechner-Objekt erzeugen*/
			this.model = new MKrechner();
		}
	}

	/*Getter für Model*/
	public MKrechner getModel(){
		return this.model;
	}
	
	/*Setter für Model*/
	public void setModel(MKrechner pModel){
		this.model = pModel;
	}
	
	/*Berechnet Bmi-Wert indem erdie Eingegebenen 
	 * Werte prüft und an das Model übermittelt.*/
	public double berechneBMI(double gewicht,double groesse){
		/*Prüfe ob die Eingaben für Gewicht und 
		 * Größe größer als 0 sind*/
		System.out.println(groesse);
		
		if(gewicht > 0 && groesse >0){
			/*ist das der Fall: soll das model den 
			 * Bmi berechnen (Werte werden durchgereicht), das
			 * Ergebnis (bmi) wird zurückgegeben*/
			
			return model.berechne(gewicht, groesse);
		}else{
			/*Falls ein Werte fehlerhaft ist wird eine Exception ausgelöst
			 * und eine Meldung zurückgegeben*/
			throw new IllegalArgumentException("Gewicht und Größe müssen größer 0 sein.");
		}
		
		
	}
	
	/*Polymorphe (Vielgestaltigkeit) Methode: Interpretiere Basis*/
	public String interpretiereBMI(double gewicht, double groesse){
		double bmi = this.berechneBMI(gewicht, groesse);
		return this.model.interpretiere(bmi);
	}
	
	/*Polymorphe (Vielgestaltigkeit) Methode: Interpretiere erweitert*/
	public String interpretiereBMI(double gewicht, double groesse, int alter, String geschlecht){
		/*Berechnung sicherstellen*/
		double bmi = this.berechneBMI(gewicht, groesse);
		
		/*Interpretiere erweitert*/
		return this.model.interpretiere(bmi, alter, geschlecht);
	}
	
	/*Entscheidet automatisch, ob die einfache oder 
	 * erweiterte Interpretation genutzt wird*/
	public String interpretiereIntelligent(double gewicht, double groesse, int alter, String geschlecht){
		/*Berechnung sicherstellen*/
		double bmi = this.berechneBMI(gewicht, groesse);
		
		boolean alterGueltig = alter > 0;
		boolean geschlechtGueltig = geschlecht != null && !geschlecht.trim().isEmpty();
		
		if(alterGueltig && geschlechtGueltig ){
			/*interpretiere erweitert*/
			return this.model.interpretiere(bmi, alter, geschlecht);
		}else{
			/*interpretiere Basis*/
			return this.model.interpretiere(bmi);
		}
		
	}
	
	/*Schreibt den Wert in die Datenbank*/
	public void speichereBerechnung(DatabaseConnector db, double gewicht, double groesse, int alter, int geschlecht){
		
	}
	
    @Override
    public String toString() {
        return "BmiManager{model=" + (model != null ? model.toString() : "null") + "}";
    }
}
