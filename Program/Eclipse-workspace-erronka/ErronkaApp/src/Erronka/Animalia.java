package Erronka;

import java.time.LocalDate;
import java.time.Period;

public class Animalia {
	protected String animaliMota;
	protected int animaliId;
	protected String izena;
	protected LocalDate jaiotzeData;
	protected double pisua;
	protected boolean txertatuta;
	protected boolean adopzioan;
	protected Zauria zauria;
	
	public Animalia(String animaliMota, int animaliId, String izena, LocalDate jaiotzeData, double pisua, boolean txertatuta,
			boolean adopzioan, Zauria zauria) {
		
		this.animaliMota = animaliMota;
		this.animaliId = animaliId;
		this.izena = izena;
		this.jaiotzeData = jaiotzeData;
		this.pisua = pisua;
		this.txertatuta = txertatuta;
		this.adopzioan = adopzioan;
		this.zauria = zauria;
	}
	

	public Animalia(int animaliId, String izena, LocalDate jaiotzeData, double pisua, boolean txertatuta, boolean adopzioan,
			Zauria zauria) {
		super();
		this.animaliId = animaliId;
		this.izena = izena;
		this.jaiotzeData = jaiotzeData;
		this.pisua = pisua;
		this.txertatuta = txertatuta;
		this.adopzioan = adopzioan;
		this.zauria = zauria;
	}
	
	public void adinaKalkulatu(Animalia animalia) {
		LocalDate eguna = LocalDate.now();
		LocalDate jaio = animalia.getJaiotzeData();
		
		System.out.println(Period.between(jaio, eguna));
		
	}


	public String getAnimaliMota() {
		return animaliMota;
	}

	public void setAnimaliMota(String animaliMota) {
		this.animaliMota = animaliMota;
	}

	public int getanimaliId() {
		return animaliId;
	}

	public void setId(int animaliId) {
		this.animaliId = animaliId;
	}

	public String getIzena() {
		return izena;
	}

	public void setIzena(String izena) {
		this.izena = izena;
	}

	public LocalDate getJaiotzeData() {
		return jaiotzeData;
	}

	public void setJaiotzeData(LocalDate jaiotzeData) {
		this.jaiotzeData = jaiotzeData;
	}

	public double getPisua() {
		return pisua;
	}

	public void setPisua(double pisua) {
		this.pisua = pisua;
	}

	public boolean isTxertatuta() {
		return txertatuta;
	}

	public void setTxertatuta(boolean txertatuta) {
		this.txertatuta = txertatuta;
	}

	public boolean isAdopzioan() {
		return adopzioan;
	}

	public void setAdopzioan(boolean adopzioan) {
		this.adopzioan = adopzioan;
	}

	public Zauria getZauria() {
		return zauria;
	}

	public void setZauria(Zauria zauria) {
		this.zauria = zauria;
	}

	@Override
	public String toString() {
		return "Animalia Mota = " + animaliMota + ", id = " + animaliId + ", izena = " + izena + ", jaiotzeData = "
				+ jaiotzeData + ", pisua = " + pisua+"Kg" + ", txertatuta = " + txertatuta + ", adopzioan = " + adopzioan
				+ ", zauria -> " + zauria +" ";
	}
	
	
	
}
