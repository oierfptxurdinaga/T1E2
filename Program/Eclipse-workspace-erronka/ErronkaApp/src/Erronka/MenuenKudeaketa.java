package Erronka;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class MenuenKudeaketa {
	
	public static void AnimaliakErakutsi(ArrayList<Animalia> listaAnimali) {
		int i = 1;
		for (Animalia animalia : listaAnimali) {
			System.out.println(i+". "+animalia);
			i++;
		}
		
	}
	public static void AnimaliakErakutsiZauritutak(ArrayList<Animalia> listaAnimali) {
		Scanner teklatua = new Scanner(System.in);
		Zauria ezZauritua = new Zauria(false, null, null);
		int i = 0;
		int aukera;
		for (Animalia animalia : listaAnimali) {
			System.out.println(i+1+". "+animalia);
			i++;
		}
		i = 0;
		System.out.println("Zaurituta dauden animaliak, aukeratu bat sendatzeko");
		String aukeraStr = teklatua.nextLine();
		aukera = Integer.parseInt(aukeraStr)-1;
			if(aukera < listaAnimali.size()) {
				listaAnimali.get(aukera).setZauria(ezZauritua);
				listaAnimali.get(aukera).setAdopzioan(true);
				listaAnimali.remove(aukera);
		}
		
			
		}
		
	
	
	
	public static void animaliakSartu(ArrayList<Animalia> listaAnimaliak, ArrayList<Animalia> listaAnimaliakZauritutak) {
		Scanner teklatua = new Scanner(System.in);
		Zauria ezZauritua = new Zauria(false, null, null);
	
		System.out.print("Sartu animali mota -> ");
		String mota = teklatua.nextLine();
		System.out.print("Sartu animali izena -> ");
		String izena = teklatua.nextLine();
		System.out.print("Sartu animali arraza -> ");
		String arraza = teklatua.nextLine();
		System.out.print("Sartu animali jaiotze data (Urtea) -> ");
		String urteaSTR = teklatua.nextLine();
		int urtea = Integer.parseInt(urteaSTR);
		System.out.print("Sartu animali (Hilabetea) -> ");
		String hilabeteSTR = teklatua.nextLine();
		int hilabete = Integer.parseInt(hilabeteSTR);
		System.out.print("Sartu animali (Eguna) -> ");
		String egunaSTR = teklatua.nextLine();
		int eguna = Integer.parseInt(egunaSTR);
		System.out.print("Sartu animali Pisua (Kg) -> ");
		String pisuaSTR = teklatua.nextLine();
		double pisua = Double.parseDouble(pisuaSTR);
		System.out.print("Sartu animali Txertatuta badagoen (Bai/Ez) -> ");
		String txertatutaSTR = teklatua.nextLine();
		boolean txertatuta;
		if(txertatutaSTR.equalsIgnoreCase("bai")) {
			txertatuta = true;
		}else {
			txertatuta = false;
		}
		System.out.print("Sartu animali zauririk badauka (Bai/Ez)-> ");
		String zauritutaSTR = teklatua.nextLine();
		boolean zaurituta;
		if(zauritutaSTR.equalsIgnoreCase("bai")) {
			zaurituta = true;
		}else {
			zaurituta = false;
		}
		
		String larritasuna;
		String zaurimota;
		Zauria zauriaOBJ = ezZauritua;
		if(zaurituta == true) {
		System.out.print("Sartu zauri mota -> ");
		zaurimota = teklatua.nextLine();
		System.out.print("Sartu zauriaren larritasuna (Larria, Ertaina edo Arina) -> ");
		larritasuna = teklatua.nextLine().toUpperCase();
		if(Zauria.isErtaina(larritasuna)) {
			zauriaOBJ = new Zauria(zaurituta, zaurimota, Zauria.Larritasuna.ERTAINA);
		}else if(Zauria.isARINA(larritasuna)) {
			zauriaOBJ = new Zauria(zaurituta, zaurimota, Zauria.Larritasuna.ARINA);
		}else if(Zauria.isLARRIA(larritasuna)) {
			zauriaOBJ = new Zauria(zaurituta, zaurimota, Zauria.Larritasuna.LARRIA);
		}
		
		}else {
			larritasuna = null;
			zaurimota = null;
		}
		boolean adopzioan = true;
		Txakurra tx = null;
		Katua ka = null;
		BesteAnimaliak ba = null;
		if(mota.equalsIgnoreCase("Txakurra")) {
			//CONSTRUCTOR
			tx = new Txakurra(listaAnimaliak.size() +1, izena, LocalDate.of(urtea, hilabete, eguna), pisua, txertatuta, adopzioan, zauriaOBJ, arraza);
			
			if(zaurituta) {
				//METERLO EN EL DE APOYO PARA EL VETERINARIO
				tx.setAdopzioan(false);
				listaAnimaliakZauritutak.add(tx);
				listaAnimaliak.add(tx);
				
			}else {
				//METERLO EN EL ARRAY NORMAL
				listaAnimaliak.add(tx);
			}
		}else if(mota.equalsIgnoreCase("Katua")) {
			//CONSTRUCTOR
			ka = new Katua(listaAnimaliak.size() +1, izena, LocalDate.of(urtea, hilabete, eguna), pisua, txertatuta, adopzioan, zauriaOBJ, arraza);
			
			if(zaurituta) {
				//METERLO EN EL DE APOYO PARA EL VETERINARIO
				ka.setAdopzioan(false);
				listaAnimaliakZauritutak.add(ka);
				listaAnimaliak.add(ka);
			}else {
				//METERLO EN EL ARRAY NORMAL
				listaAnimaliak.add(ka);
			}
		}else {
			//CONSTRUCTOR
			ba = new BesteAnimaliak(mota ,listaAnimaliak.size() +1, izena, LocalDate.of(urtea, hilabete, eguna), pisua, txertatuta, adopzioan, zauriaOBJ);
			
			if(zaurituta) {
				//METERLO EN EL DE APOYO PARA EL VETERINARIO
				ba.setAdopzioan(false);
				listaAnimaliakZauritutak.add(ba);
				listaAnimaliak.add(ba);
			}else {
				//METERLO EN EL ARRAY NORMAL
				listaAnimaliak.add(ba);
			}
			
		}
		
}
}
