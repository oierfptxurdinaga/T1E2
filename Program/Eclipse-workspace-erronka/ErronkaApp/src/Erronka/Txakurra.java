package Erronka;

import java.time.LocalDate;

public class Txakurra extends Animalia {
	
	private String arraza;
	
	public Txakurra( int animaliId, String izena, LocalDate jaiotzeData, double pisua, boolean txertatuta,
			boolean adopzioan, Zauria zauria, String arraza) {
		super(animaliId, izena, jaiotzeData, pisua, txertatuta, adopzioan, zauria);
		this.arraza = arraza;
		this.animaliMota = "Txakurra";
		
	}

	public String getArraza() {
		return arraza;
	}

	public void setArraza(String arraza) {
		this.arraza = arraza;
	}

	@Override
	public String toString() {
		return super.toString()+" arraza = " + arraza + ".";
	}
	
	
	
	

}
