package Erronka;
import java.io.File;
import java.io.IOException;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import java.util.ArrayList;
import java.util.Scanner;


public class LoginXML {
	
	public static void login(ArrayList<Animalia> listaAnimali, ArrayList<Animalia> listaAnimaliZaurituak, ArrayList<Animalia> listaAnimaliItxaropenean){
		Scanner teklatua = new Scanner(System.in);
		
		File fitxategia = new File("Erabiltzaileak.xml");
		Document dokumentua = null;
		try {
			dokumentua = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(fitxategia);
		} catch (SAXException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		}
		NodeList erabiltzaileak = dokumentua.getElementsByTagName("Erabiltzailea");
		
		String rola = null;
		String erabiltzaileIzena = "";
		
		while(rola == null) {
			System.out.println("Sartu zure erabiltzailearen izena: ");
			erabiltzaileIzena = teklatua.nextLine();
			
			System.out.println("Sartu zure pasahitza: ");
			String pasahitza = teklatua.nextLine();
			
			for(int i = 0; i < erabiltzaileak.getLength(); i++) {
				Element erab = (Element) erabiltzaileak.item(i);
				
				String erabiltzaileXML = erab.getElementsByTagName("ErabiltzaileIzena").item(0).getTextContent();
				String pasahitzaXML = erab.getElementsByTagName("Pasahitza").item(0).getTextContent();
					if(erabiltzaileXML.equals(erabiltzaileIzena) && pasahitzaXML.equals(pasahitza)) {
						rola = erab.getElementsByTagName("Rola").item(0).getTextContent();
						break;
					}
				
			}
			if(rola == null) {
				System.out.println("Datu okerrak");
			}
		}
			System.out.println("Ongi etorri "+erabiltzaileIzena+" Zure rola: "+rola+".");
			
			switch(rola) {
			case "Erabiltzailea":
					MenuaInprimatu.menuErab(listaAnimali, listaAnimaliZaurituak, listaAnimaliItxaropenean);
				break;
			case "Albaitaria":
					MenuaInprimatu.menuAlbaitari(listaAnimali, listaAnimaliZaurituak, listaAnimaliItxaropenean);
				break;
			case "Admin":
					MenuaInprimatu.menuAdmin(listaAnimali, listaAnimaliZaurituak, listaAnimaliItxaropenean);
				break;
			}
	}

}
