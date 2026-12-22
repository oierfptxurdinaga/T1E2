package Erronka;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuaInprimatu {
	
	public static void menuErab(ArrayList<Animalia> listaAnimali, ArrayList<Animalia> listaAnimaliZaurituak, ArrayList<Animalia> listaAnimaliItxaropenean) {
	int aukera = 0;
	Scanner teklatua = new Scanner(System.in);
	
	do{
		System.out.println("");
		System.out.println("");
		System.out.println("###Erabiltzaile Menua###");
		System.out.println("1. Animaliak ikusi");
		System.out.println("2. Animali bat adopzioan eman");
		System.out.println("3. Animali bat adoptatu");
		System.out.println("4. Produktuak");
		System.out.println("5. Gure informazio(Provisional)");
		System.out.println("0. Irten");
		
		String aukeraSTR = teklatua.nextLine();
		aukera = Integer.parseInt(aukeraSTR);
		
		switch(aukera) {
		case 1: MenuenKudeaketa.AnimaliakErakutsi(listaAnimali);
			break;
		case 2: MenuenKudeaketa.animaliakSartu(listaAnimali, listaAnimaliZaurituak);
			break;
		case 3: 
			break;
		case 4:
			break;
		case 5:
			break;
		}
	}while(aukera != 0);
		
	
	}
	
	public static void menuAdmin(ArrayList<Animalia> listaAnimali, ArrayList<Animalia> listaAnimaliZaurituak, ArrayList<Animalia> listaAnimaliItxaropenean) {
		Scanner teklatua = new Scanner(System.in);
		int aukera = 0;
		
		do{
			System.out.println("");
			System.out.println("");
			System.out.println("###Admin Menua###");
			System.out.println("1. Animaliak ikusi");
			System.out.println("2. Animali bat adopzioan eman");
			System.out.println("3. Animali bat adoptatu");
			System.out.println("4. Produktuak");
			System.out.println("5. Bigarren aukera estatistikak");
			System.out.println("0. Irten");
			
			String aukeraSTR = teklatua.nextLine();
			aukera = Integer.parseInt(aukeraSTR);
			
			switch(aukera) {
			case 1: MenuenKudeaketa.AnimaliakErakutsi(listaAnimali);
				break;
			case 2: MenuenKudeaketa.animaliakSartu(listaAnimali, listaAnimaliZaurituak);
				break;
			case 3: 
				break;
			case 4:
				break;
			case 5:
				break;
			}
		}while(aukera != 0);
			
		
		}
	
	public static void menuAlbaitari(ArrayList<Animalia> listaAnimali, ArrayList<Animalia> listaAnimaliZaurituak, ArrayList<Animalia> listaAnimaliItxaropenean) {
		Scanner teklatua = new Scanner(System.in);
		int aukera = 0;
		
		
		
		do{
			System.out.println("");
			System.out.println("");
			System.out.println("###Albaitari Menua###");
			System.out.println("1. Animaliak ikusi");
			System.out.println("2. Animali bat adopzioan eman");
			System.out.println("3. Animali bat adoptatu");
			System.out.println("4. Zaurituta dauden animaliak ikusi");
			System.out.println("0. Irten");
			
			String aukeraSTR = teklatua.nextLine();
			aukera = Integer.parseInt(aukeraSTR);
			
			switch(aukera) {
			case 1: MenuenKudeaketa.AnimaliakErakutsi(listaAnimali);
				break;
			case 2: MenuenKudeaketa.animaliakSartu(listaAnimali, listaAnimaliZaurituak);
				break;
			case 3: 
				break;
			case 4: MenuenKudeaketa.AnimaliakErakutsiZauritutak(listaAnimaliZaurituak);
				break;
			}
		}while(aukera != 0);
			
		
		}
	
	
}	
