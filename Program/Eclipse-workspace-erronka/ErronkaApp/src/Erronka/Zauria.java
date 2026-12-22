package Erronka;

import java.time.LocalDate;

public class Zauria {
	public enum Larritasuna{
		LARRIA, ERTAINA, ARINA
	}
	
	private boolean zaurituta;
	private String zauria;
	private Larritasuna larritasuna;
	
	public Zauria(boolean zaurituta, String zauria, Larritasuna larritasuna) {
		super();
		this.zaurituta = zaurituta;
		this.zauria = zauria;
		this.larritasuna = larritasuna;
	}
	
	public static boolean isErtaina(String larritasunaSTR) {
		boolean balidatu = true;
		if(Zauria.Larritasuna.ERTAINA.toString().equalsIgnoreCase(larritasunaSTR)) {
			balidatu = true;	
		}else {
			balidatu = false;
		}
		return balidatu;
	}
	
	public static boolean isARINA(String larritasunaSTR) {
		boolean balidatu = true;
		if(Zauria.Larritasuna.ARINA.toString().equalsIgnoreCase(larritasunaSTR)) {
			balidatu = true;	
		}else {
			balidatu = false;
		}
		return balidatu;
	}
	
	public static boolean isLARRIA(String larritasunaSTR) {
		boolean balidatu = true;
		if(Zauria.Larritasuna.LARRIA.toString().equalsIgnoreCase(larritasunaSTR)) {
			balidatu = true;	
		}else {
			balidatu = false;
		}
		return balidatu;
	}
	

	public boolean isZaurituta() {
		return zaurituta;
	}

	public void setZaurituta(boolean zaurituta) {
		this.zaurituta = zaurituta;
	}

	public String getZauria() {
		return zauria;
	}

	public void setZauria(String zauria) {
		this.zauria = zauria;
	}

	public Larritasuna getLarritasuna() {
		return larritasuna;
	}

	public void setLarritasuna(Larritasuna larritasuna) {
		this.larritasuna = larritasuna;
	}

	@Override
	public String toString() {
		return " zaurituta = " + zaurituta + ", zauria = " + zauria + ", larritasuna = " + larritasuna + " ";
	}
	
	
}
