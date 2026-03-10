package es.upm.dit.prog.practica4;

public class SelectorSateliteCompatible implements SelectorSatelite{
	private Posicion pos;

	public SelectorSateliteCompatible(Posicion pos) {
		this.pos = pos;
	}

	public boolean seleccionar(Satelite s) {
		if(s == null || !s.isCompatible(this.pos)) {
			return false;
		}
		return true;
	}
	

}
