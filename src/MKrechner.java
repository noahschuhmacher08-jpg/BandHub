
package mvc;

public class MKrechner {
  // Deklaration der Eigenschaften (Attribute)
  // Attribute speichern den Zustand des Objekts (z.B. Gewicht, GrÃ¶ÃŸe, Ergebnis, Kategorie)
  private double groesse;
  private double gewicht;
  private double ergebnis;
  private String kategorie;
  
  // Standard (Default) Konstruktor
    /**
     * Standard-Konstruktor: Initialisiert ein neues Objekt ohne Werte.
     * Konstruktoren werden beim Erzeugen eines Objekts aufgerufen und setzen die Anfangswerte der Attribute.
     */
    public MKrechner(){
      // Standardwerte können hier gesetzt werden
    }
  
  // Getter: Ermittelt Eigenschaftswert eines Objektes
    /**
     * Getter-Methoden geben den Wert eines privaten Attributs zurÃ¼ck.
     * Sie ermÃ¶glichen kontrollierten Lesezugriff von auÃŸen.
     */
    public double getGroesse(){
      return groesse;
    }
    public double getGewicht(){
      return gewicht;
    }
    public double getErgebnis(){
      return ergebnis;
    }
    public String getKategorie(){
      return this.kategorie;
    }
  
  // Setter: Ãœbermittelt Eigenschaftswert an das Attribut des Objektes
    /**
     * Setter-Methoden setzen den Wert eines privaten Attributs.
     * Sie ermÃ¶glichen kontrollierten Schreibzugriff von auÃŸen und kÃ¶nnen Validierung enthalten.
     */
    public void setGroesse(double pGroesse){
      // Beispiel für Validierung: Grröße muss positiv sein
      this.groesse = pGroesse;
    }
    public void setGewicht(double pGewicht){
      this.gewicht = pGewicht;
    }
    public void setErgebnis(double pErgebnis){
      this.ergebnis = pErgebnis;
    }  
    public void setKategorie(String pKategorie){
      this.kategorie = pKategorie;
    }
  
  // Sonstige Methoden: Methoden die mehr kÃ¶nnen als nur er- und Ã¼bermitteln
    /**
     * Fachmethode: Setzt Gewicht und GrÃ¶ÃŸe und berechnet den BMI.
     * Methoden wie diese fÃ¼hren Logik aus und verÃ¤ndern den Zustand des Objekts.
     */
    public double berechne(double pGewicht, double pGroesse) {
      this.gewicht = pGewicht;
      this.groesse = pGroesse;
      if (pGroesse > 0) {
        this.ergebnis = pGewicht / (pGroesse * pGroesse);
      } else {
        this.ergebnis = 0;
      }
      return this.ergebnis;
    }

    /**
     * Alte Methode bleibt zur KompatibilitÃ¤t erhalten.
     */
    public void berechnen(){
      this.ergebnis = this.gewicht / (this.groesse * this.groesse);
    }
    
    public String interpretiere(){
        if (this.ergebnis >= 40) {
          this.kategorie = "Adipositas Grad III";
        }else if(this.ergebnis >= 35 && this.ergebnis < 40){
          this.kategorie = "Adipositas Grad II";
        }else if(this.ergebnis>= 30 && this.ergebnis< 35){
          this.kategorie = "Adipositas Grad I";
        } else if(this.ergebnis >= 25 && this.ergebnis < 30){
          this.kategorie = "Prädipositas";
        } else if(this.ergebnis >= 18.5 && this.ergebnis < 25){
          this.kategorie = "Normalgewicht";
        } else if(this.ergebnis >= 17 && this.ergebnis < 18.5){
          this.kategorie = "Leichtes Untergewicht";
        } else if(this.ergebnis >= 16 && this.ergebnis < 17){
          this.kategorie = "Mäßiges Untergewicht";
        } else{
          this.kategorie = "Starkes Untergewicht";
        }
        return this.kategorie;
      }

    /**
     * Interpretiert das Ergebnis und setzt die Kategorie entsprechend dem BMI-Wert.
     * Zeigt, wie Methoden komplexere Logik umsetzen können.
     */
    public String interpretiere(double bmi){
      if (bmi >= 40) {
        this.kategorie = "Adipositas Grad III";
      }else if(bmi >= 35 && bmi < 40){
        this.kategorie = "Adipositas Grad II";
      }else if(bmi>= 30 && bmi< 35){
        this.kategorie = "Adipositas Grad I";
      } else if(bmi >= 25 && bmi < 30){
        this.kategorie = "Prädipositas";
      } else if(bmi >= 18.5 && bmi < 25){
        this.kategorie = "Normalgewicht";
      } else if(bmi >= 17 && bmi < 18.5){
        this.kategorie = "Leichtes Untergewicht";
      } else if(bmi >= 16 && bmi < 17){
        this.kategorie = "Mäßiges Untergewicht";
      } else{
        this.kategorie = "Starkes Untergewicht";
      }
      return this.kategorie;
    }

    /**
     * Polymorphe Methode (Überladung): Interpretiert BMI unter Berücksichtigung von Alter und Geschlecht.
     * 
     * @param pGewicht Körpergewicht in kg
     * @param pGroesse Körpergröße in Metern
     * @param pAlter Alter der Person in Jahren
     * @param pGeschlecht Geschlecht ("mÃ¤nnlich" oder "weiblich")
     */
    public void interpretiere(double pGewicht, double pGroesse, int pAlter, String pGeschlecht) {
      // Zuerst BMI berechnen
      this.berechne(pGewicht, pGroesse);
      
      // Alters- und geschlechtsspezifische Interpretation
      if (pAlter < 25) {
        // Junge Erwachsene (< 25 Jahre)
        if (this.ergebnis < 19) {
          this.kategorie = "Untergewicht";
        } else if (this.ergebnis < 24) {
          this.kategorie = "Normalgewicht";
        } else {
          this.kategorie = "Übergewicht";
        }
      } else if (pAlter >= 65) {
        // Senioren (â‰¥ 65 Jahre)
        if (this.ergebnis < 22) {
          this.kategorie = "Untergewicht";
        } else if (this.ergebnis < 28) {
          this.kategorie = "Normalgewicht";
        } else {
          this.kategorie = "Übergewicht";
        }
      } else {
        // Erwachsene (25-64 Jahre) - geschlechtsspezifisch
        if (pGeschlecht.equalsIgnoreCase("männlich")) {
          if (this.ergebnis < 20) {
            this.kategorie = "Untergewicht";
          } else if (this.ergebnis < 25) {
            this.kategorie = "Normalgewicht";
          } else {
            this.kategorie = "Übergewicht";
          }
        } else {
          // Weiblich
          if (this.ergebnis < 19) {
            this.kategorie = "Untergewicht";
          } else if (this.ergebnis < 24) {
            this.kategorie = "Normalgewicht";
          } else {
            this.kategorie = "Übergewicht";
          }
        }
      }

    }
    
    public String interpretiere(double bmi, int alter, String geschlecht){
    	if (alter < 25) {
            // Junge Erwachsene (< 25 Jahre)
            if (this.ergebnis < 19) {
              this.kategorie = "Untergewicht";
            } else if (this.ergebnis < 24) {
              this.kategorie = "Normalgewicht";
            } else {
              this.kategorie = "Übergewicht";
            }
          } else if (alter >= 65) {
            // 
            if (this.ergebnis < 22) {
              this.kategorie = "Untergewicht";
            } else if (this.ergebnis < 28) {
              this.kategorie = "Normalgewicht";
            } else {
              this.kategorie = "Übergewicht";
            }
          } else {
            // Erwachsene (25-64 Jahre) - geschlechtsspezifisch
            if (geschlecht.equalsIgnoreCase("männlich")) {
              if (this.ergebnis < 20) {
                this.kategorie = "Untergewicht";
              } else if (this.ergebnis < 25) {
                this.kategorie = "Normalgewicht";
              } else {
                this.kategorie = "Übergewicht";
              }
            } else {
              // Weiblich
              if (this.ergebnis < 19) {
                this.kategorie = "Untergewicht";
              } else if (this.ergebnis < 24) {
                this.kategorie = "Normalgewicht";
              } else {
                this.kategorie = "Übergewicht";
              }
            }
          }
    	
    	return this.kategorie;
    }

    public String toString(){
      return "BMI: " + this.ergebnis + ", Kategorie: " + this.kategorie;
    } 

  }

