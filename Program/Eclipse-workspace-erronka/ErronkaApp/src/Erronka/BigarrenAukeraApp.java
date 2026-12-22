package Erronka;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.Scanner;

import Erronka.Zauria.Larritasuna;

public class BigarrenAukeraApp {

	public static void main(String[] args) {
		Scanner teklatua = new Scanner(System.in);
		
		Zauria ezZauritua = new Zauria(false, null, null);
		
		Txakurra txakur1 = new Txakurra(1, "Bobby", LocalDate.of(2018, 3, 5), 5.5, true, true, ezZauritua, "Beagle");
		Txakurra txakur2 = new Txakurra(2, "Max", LocalDate.of(2020, 12, 2), 2.1, false, false, new Zauria(true, "koskorra", Zauria.Larritasuna.ERTAINA), "Chihuahua");
		
		Katua katu1 = new Katua(3, "Goku", LocalDate.of(2022, 1, 13), 3.2, true, true, ezZauritua, "Siames");
		Katua katu2 = new Katua(4, "Bimba", LocalDate.of(2025, 4, 4), 4, true, false, new Zauria(true, "Hozkada", Zauria.Larritasuna.ERTAINA), "Esfinge");
		
		BesteAnimaliak BA1 = new BesteAnimaliak("Loro", 5, "Tximu" , LocalDate.of(2025, 4, 4), 0.7, true, true, ezZauritua);
		BesteAnimaliak BA2 = new BesteAnimaliak("Untxia", 6, "Nidoran" , LocalDate.of(2026, 7, 1), 1.2, true, false, new Zauria(true, "Anka apurtuta", Zauria.Larritasuna.LARRIA));
		
		ArrayList<Animalia> listaAnimaliak = new ArrayList<>();
		ArrayList<Animalia> listaAnimaliakZauritutak = new ArrayList<>();
		ArrayList<Animalia> listaAnimaliakItxaropenean = new ArrayList<>();
		
		listaAnimaliakZauritutak.add(txakur2);
		listaAnimaliakZauritutak.add(katu2);
		listaAnimaliakZauritutak.add(BA2);
		
		listaAnimaliak.add(txakur1);
		listaAnimaliak.add(txakur2);
		listaAnimaliak.add(katu1);
		listaAnimaliak.add(katu2);
		listaAnimaliak.add(BA1);
		listaAnimaliak.add(BA2);
		
		LoginXML.login(listaAnimaliak, listaAnimaliakZauritutak, listaAnimaliakItxaropenean);
		
//		System.out.print("Sartu animali mota -> ");
//		String mota = teklatua.nextLine();
//		System.out.print("Sartu animali izena -> ");
//		String izena = teklatua.nextLine();
//		System.out.print("Sartu animali arraza -> ");
//		String arraza = teklatua.nextLine();
//		System.out.print("Sartu animali jaiotze data (Urtea) -> ");
//		String urteaSTR = teklatua.nextLine();
//		int urtea = Integer.parseInt(urteaSTR);
//		System.out.print("Sartu animali (Hilabetea) -> ");
//		String hilabeteSTR = teklatua.nextLine();
//		int hilabete = Integer.parseInt(hilabeteSTR);
//		System.out.print("Sartu animali (Eguna) -> ");
//		String egunaSTR = teklatua.nextLine();
//		int eguna = Integer.parseInt(egunaSTR);
//		System.out.print("Sartu animali Pisua (Kg) -> ");
//		String pisuaSTR = teklatua.nextLine();
//		double pisua = Double.parseDouble(pisuaSTR);
//		System.out.print("Sartu animali Txertatuta badagoen (Bai/Ez) -> ");
//		String txertatutaSTR = teklatua.nextLine();
//		boolean txertatuta;
//		if(txertatutaSTR.equalsIgnoreCase("bai")) {
//			txertatuta = true;
//		}else {
//			txertatuta = false;
//		}
//		System.out.print("Sartu animali zauririk badauka (Bai/Ez)-> ");
//		String zauritutaSTR = teklatua.nextLine();
//		boolean zaurituta;
//		if(zauritutaSTR.equalsIgnoreCase("bai")) {
//			zaurituta = true;
//		}else {
//			zaurituta = false;
//		}
//		
//		String larritasuna;
//		String zaurimota;
//		Zauria zauriaOBJ = ezZauritua;
//		if(zaurituta == true) {
//		System.out.print("Sartu zauri mota -> ");
//		zaurimota = teklatua.nextLine();
//		System.out.print("Sartu zauriaren larritasuna (Larria, Ertaina edo Arina) -> ");
//		larritasuna = teklatua.nextLine().toUpperCase();
//		if(Zauria.isErtaina(larritasuna)) {
//			zauriaOBJ = new Zauria(zaurituta, zaurimota, Zauria.Larritasuna.ERTAINA);
//		}else if(Zauria.isARINA(larritasuna)) {
//			zauriaOBJ = new Zauria(zaurituta, zaurimota, Zauria.Larritasuna.ARINA);
//		}else if(Zauria.isLARRIA(larritasuna)) {
//			zauriaOBJ = new Zauria(zaurituta, zaurimota, Zauria.Larritasuna.LARRIA);
//		}
//		
//		}else {
//			larritasuna = null;
//			zaurimota = null;
//		}
//		boolean adopzioan = true;
//		Txakurra tx = null;
//		Katua ka = null;
//		BesteAnimaliak ba = null;
//		if(mota.equalsIgnoreCase("Txakurra")) {
//			//CONSTRUCTOR
//			tx = new Txakurra(listaAnimaliak.size() +1, izena, LocalDate.of(urtea, hilabete, eguna), pisua, txertatuta, adopzioan, zauriaOBJ, arraza);
//			
//			if(zaurituta) {
//				//METERLO EN EL DE APOYO PARA EL VETERINARIO
//				tx.setAdopzioan(false);
//				listaAnimaliakZauritutak.add(tx);
//				listaAnimaliak.add(tx);
//				
//			}else {
//				//METERLO EN EL ARRAY NORMAL
//				listaAnimaliak.add(tx);
//			}
//		}else if(mota.equalsIgnoreCase("Katua")) {
//			//CONSTRUCTOR
//			ka = new Katua(listaAnimaliak.size() +1, izena, LocalDate.of(urtea, hilabete, eguna), pisua, txertatuta, adopzioan, zauriaOBJ, arraza);
//			
//			if(zaurituta) {
//				//METERLO EN EL DE APOYO PARA EL VETERINARIO
//				ka.setAdopzioan(false);
//				listaAnimaliakZauritutak.add(ka);
//				listaAnimaliak.add(ka);
//			}else {
//				//METERLO EN EL ARRAY NORMAL
//				listaAnimaliak.add(ka);
//			}
//		}else {
//			//CONSTRUCTOR
//			ba = new BesteAnimaliak(mota ,listaAnimaliak.size() +1, izena, LocalDate.of(urtea, hilabete, eguna), pisua, txertatuta, adopzioan, zauriaOBJ);
//			
//			if(zaurituta) {
//				//METERLO EN EL DE APOYO PARA EL VETERINARIO
//				ba.setAdopzioan(false);
//				listaAnimaliakZauritutak.add(ba);
//				listaAnimaliak.add(ba);
//			}else {
//				//METERLO EN EL ARRAY NORMAL
//				listaAnimaliak.add(ba);
//			}
//			
//		}
		for (Animalia animalia : listaAnimaliakZauritutak) {
			System.out.println(animalia);
		}
		System.out.println(" ");
		for (Animalia animalia : listaAnimaliak) {
			System.out.println(animalia);
		}
	}

}
