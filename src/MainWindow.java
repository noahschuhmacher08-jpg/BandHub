package mvc;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;

import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.GridLayout;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

public class MainWindow extends JFrame
{
	private MKManager controller;
	private JPanel contentPane;
	private JLabel lbBanner;
	private JTextField tfGewicht;
	private JTextField tfGroesse;
	private final ButtonGroup bgGeschlecht = new ButtonGroup();
	private String[] altersgruppen =new String[] {"-- nicht angegeben --", "18-25", "25-34", "35-44", "45-54", "55-64", "65-74", "75+"};
	private JComboBox cbAlter;
	private JRadioButton rbMaennlich;
	private JRadioButton rbWeiblich;
	private JTextArea taErgebnis;
	private JButton btBerechneBmi;
	private JButton btInterpretiereBmi;
	private JButton btLeeren;
	private JButton btSchliessen;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run()
			{
				try
				{
					MainWindow frame = new MainWindow();
					frame.setVisible(true);
				}
				catch (Exception e)
				{
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainWindow()
	{
		this.initializeGUI();
	}
	
	//Hilfsmethoden (Kapselung)
	
	private void initializeGUI(){
		//WICHTIG: Objekt des Managers erzeugen
		controller = new MKManager();
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 422, 561);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(0, 1, 0, 0));
		
		JPanel paImages = new JPanel();
		contentPane.add(paImages);
		paImages.setLayout(new GridLayout(2, 1, 5, 5));
		
		lbBanner = new JLabel("");
		paImages.add(lbBanner);
		lbBanner.setIcon(new ImageIcon(MainWindow.class.getResource("/images/logo_final.png")));
		
		JLabel lbTitel = new JLabel("BMI-Rechner");
		paImages.add(lbTitel);
		lbTitel.setIcon(new ImageIcon(MainWindow.class.getResource("/images/ic_launcher.png")));
		lbTitel.setFont(new Font("Tahoma", Font.BOLD, 18));
		
		JPanel paInput = new JPanel();
		contentPane.add(paInput);
		paInput.setLayout(new GridLayout(0, 2, 2, 2));
		
		JLabel lbGewicht = new JLabel("Gewicht (kg):");
		paInput.add(lbGewicht);
		
		tfGewicht = new JTextField();
		paInput.add(tfGewicht);
		tfGewicht.setText("tfGewicht");
		tfGewicht.setColumns(10);
		
		JLabel lbGroesse = new JLabel("Gr\u00F6\u00DFe (m):");
		paInput.add(lbGroesse);
		
		tfGroesse = new JTextField();
		paInput.add(tfGroesse);
		tfGroesse.setText("tfGroesse");
		tfGroesse.setColumns(10);
		
		JLabel lbAlter = new JLabel("Alter (Jahre):");
		paInput.add(lbAlter);
		
		
		cbAlter = new JComboBox(altersgruppen);
		paInput.add(cbAlter);

		
		JLabel lbGeschlecht = new JLabel("Geschlecht:");
		paInput.add(lbGeschlecht);
		
		JPanel paGeschlechter = new JPanel();
		paInput.add(paGeschlechter);
		
		rbMaennlich = new JRadioButton("M\u00E4nnlich");
		paGeschlechter.add(rbMaennlich);
		bgGeschlecht.add(rbMaennlich);
		
		rbWeiblich = new JRadioButton("Weiblich");
		paGeschlechter.add(rbWeiblich);
		bgGeschlecht.add(rbWeiblich);
		
		JScrollPane spErgebnis = new JScrollPane();
		contentPane.add(spErgebnis);
		
		JPanel paOutput = new JPanel();
		spErgebnis.setViewportView(paOutput);
		paOutput.setLayout(new GridLayout(1, 1, 5, 5));
		
		taErgebnis = new JTextArea();
		taErgebnis.setColumns(4);
		taErgebnis.setText("taErgebnis");
		paOutput.add(taErgebnis);
		
		JPanel paActions = new JPanel();
		contentPane.add(paActions);
		paActions.setLayout(new GridLayout(2, 2, 5, 5));
		
		btBerechneBmi = new JButton("Berechne BMI");
		paActions.add(btBerechneBmi);
		
		btInterpretiereBmi = new JButton("Interpretiere BMI");
		paActions.add(btInterpretiereBmi);
		
		btLeeren = new JButton("Leeren");
		paActions.add(btLeeren);
		
		btSchliessen = new JButton("Schlie\u00DFen");
		paActions.add(btSchliessen);
		
		//Hinzufügen des Listeners (registrieren)
		this.addEventListeners();
	}
	
	//Ereignissteuerung
	private void addEventListeners(){
		//Button Berechne
		btBerechneBmi.addActionListener(e ->{
			try{
				//1. Eingaben lesen
				double gewicht = this.leseGewicht();
				double groesse = this.leseGroesse();
				

				
				//2. Verarbeite Angaben: berechne, interpretiere, suche, lösche, etc
				double bmi = this.berechne(gewicht, groesse);
				
				//3. Ausgaben anzeigen
				this.schreibeBMI(bmi);
				
			}catch(NumberFormatException ex){
				taErgebnis.setText("Fehler: Bitte nur Zahlen eingeben!");
			}
		});
		
		//Button interpretiere
		btInterpretiereBmi.addActionListener(e ->{
					try{
						//1. Eingaben lesen
						double gewicht = this.leseGewicht();
						double groesse = this.leseGroesse();
						int alter = this.leseAlter();
						String geschlecht = this.leseGeschlecht();
						

						
						//2. Verarbeite Angaben: berechne, interpretiere, suche, lösche, etc
						String kategorie = controller.interpretiereIntelligent(gewicht, groesse, alter, geschlecht);
						
						//3. Ausgaben anzeigen
						this.schreibeBMI(controller.getModel().getErgebnis());
						this.schreibeKategorie(kategorie);
						
					}catch(NumberFormatException ex){
						taErgebnis.setText("Fehler: Bitte füllen Sie das Formular vollständig aus!");
					}
				});
		
		
		//Button Schliessen
		
		//Button Leeren
		
		
	}
	
	//Eingaben lesen
	
	//Aus einem Textfeld
	private double leseGewicht(){		
		return Double.parseDouble(
				tfGewicht.getText().trim());
	}
	
	private double leseGroesse(){		
		return Double.parseDouble(
				tfGroesse.getText().trim());
	}
	
	//Aus einem Drop Down Menü
	//"18-25", "25-34", "35-44", "45-54", "55-64", "65-74", "75+"
	private int leseAlter(){
		//liest Wert (String aus der Komponente)
		String alterString = (String) cbAlter.getSelectedItem();
		
		/*Prüft die Eingabe und ermittelt den Mittelwert
		 * und gibt diesen zurück*/
		if("18-25".equals(alterString)){
			return 22;
		}else if("25-34".equals(alterString)){
			return 30;
		}else if("35-44".equals(alterString)){
			return 40;
		}else if("45-54".equals(alterString)){
			return 50;
		}else if("55-64".equals(alterString)){
			return 60;
		}else if("65-74".equals(alterString)){
			return 70;
		}else if("75+".equals(alterString)){
			return 80;
		}else{
			return 0;
		}					
	}
	
	//Aus einem RadioButton
	private String leseGeschlecht(){
	//Deklariere und 
	String geschlecht = null;
	//prüfe ob ein Radiobutton ausgewählt wurde	
		try{
			if(rbMaennlich.isSelected()){
				System.out.println(rbMaennlich.isSelected());
				geschlecht = "männlich";
			}else if(rbWeiblich.isSelected()){
				System.out.println(rbWeiblich.isSelected());
				geschlecht = "weiblich";
			}
		}
		catch(NullPointerException ex){
			JOptionPane.showMessageDialog(null, "Bitte wählen Sie ein Geschlecht aus!");
		}
		
		return geschlecht;
	}
	
	
	//Verarbeitung
	private double berechne(double gewicht, double groesse){
		//Debugging
		double bmi;
		try{
			 bmi = controller.berechneBMI(gewicht, groesse);

			
		}catch(NullPointerException ex){
			System.out.println("Ein Wert ist null!");
			bmi = 0;
		}
		return bmi;
						
	}
	
	
	//Ausgaben schreiben
	private void schreibeBMI(double bmi){
		//schreibe den Wert ins Ausgabefeld
		 taErgebnis.setText(
				 //Typisierung: Wandle den Wert (double) in einen String um
				 String.valueOf("Bmi: "+bmi));
	}
	
	private void schreibeKategorie(String kategorie){
		taErgebnis.append("\nKategorie: "+kategorie);
	}
	
	
}

