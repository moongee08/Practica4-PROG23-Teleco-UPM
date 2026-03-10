package es.upm.dit.prog.practica4;

public class SelectorSateliteEnPeligro implements SelectorSatelite{
	private Satelite[] satelites;

	public SelectorSateliteEnPeligro(Satelite[] satelites) {
		this.satelites = satelites;
	}
	public boolean seleccionar(Satelite s) {
		if(this.satelites == null || s == null) return false;
		for(int i=0; i<this.satelites.length; i++) {
			if(this.satelites[i] != null && s.enPeligro(this.satelites[i])) {
				return true;
			}
		}
		return false;
	}

}
