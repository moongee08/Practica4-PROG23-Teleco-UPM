package es.upm.dit.prog.practica4;

public class SelectorSateliteId implements SelectorSatelite {
	private String id;
	public SelectorSateliteId(String id) {
		this.id = id;
	}
	public boolean seleccionar(Satelite s) {
		if(s != null && s.getId().equals(this.id)) {
			return true;
		}
		return false;
	}
}
