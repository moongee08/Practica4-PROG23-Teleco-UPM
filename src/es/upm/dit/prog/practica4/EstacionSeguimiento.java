package es.upm.dit.prog.practica4;

import java.util.Arrays;

public class EstacionSeguimiento {

	final static int N = 10;
	private String id;
	private int nuevosSatelites;
	private Satelite[] satelites;
	
	public EstacionSeguimiento(String id) {
		this.id = id;
		this.nuevosSatelites = 0;
		this.satelites = new Satelite[N];
	}
	
	public String getId() {
		return this.id;
	}
	
	public Satelite[] getSatelites() {
		return this.satelites;
	}

	@Override
	public String toString() {
		return "EstacionSeguimiento [id=" + id + ", nuevosSatelites=" + nuevosSatelites + ", satelites="
				+ Arrays.toString(satelites) + "]";
	}
	
	public void addSatelite(Satelite s) {
		if(s == null) {
			return;
		}
		boolean space = false;
		int index = 0;
		for(int i=0; i<this.satelites.length; i++) {
			if(this.satelites[i] == null) {
				space = true;
				index = i;
				break;
			}
		}
		if(space == false) {
			for(int i=0; i<this.satelites.length-1; i++) {
				this.satelites[i] = this.satelites[i+1];
			}
			this.satelites[this.satelites.length-1] = s;
		}
		else {
			this.satelites[index] = s;
		}
	}
	public void actualizar(long t) {
		Satelite[] satelitesNoNull = this.getSatelitesValidos(new SelectorSateliteTrue());
		for(int i=0; i<satelitesNoNull.length; i++) {
			satelitesNoNull[i].mueveHasta(t);
		}
	}
	 
	public void addDeteccion(Posicion pos,long t) {
		this.actualizar(t);
		Satelite[] satelitesCompatibles = this.getSatelitesValidos(new SelectorSateliteCompatible(pos));
		if(satelitesCompatibles.length != 0) {
			satelitesCompatibles[0].detectadoEn(pos, t);
		}
		else {
			Satelite sateliteNuevo = new Satelite("AUTO" + this.nuevosSatelites,pos,t,pos,t);
			this.addSatelite(sateliteNuevo);
			this.nuevosSatelites++;
		}
	}
public Satelite [] getSatelitesValidos(SelectorSatelite s) {
	if( s == null ) s = new SelectorSateliteTrue();
	int contadorSeleccion = 0;
	for(int i=0; i<this.satelites.length; i++) {
		if(s.seleccionar(this.satelites[i])) {
			contadorSeleccion ++;
		}
	}
	Satelite[] satelitesCondicion = new Satelite[contadorSeleccion];
	int index = 0;
	for(int i=0; i<this.satelites.length; i++) {
		if(s.seleccionar(this.satelites[i])) {
			satelitesCondicion[index] = this.satelites[i];
			index++;
		}
	}
	return satelitesCondicion;
}
}
