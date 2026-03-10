package es.upm.dit.prog.practica4;

public class SelectorSateliteY implements SelectorSatelite{

	private SelectorSatelite selectsat1;
	private SelectorSatelite selectsat2;
	
	public SelectorSateliteY(SelectorSatelite selectsat1, SelectorSatelite selectsat2) {
		this.selectsat1 = selectsat1;
		this.selectsat2 = selectsat2;
	}
	@Override
	public boolean seleccionar(Satelite s) {
		if(s != null && this.selectsat1 != null && this.selectsat2 != null && this.selectsat1.seleccionar(s) && this.selectsat2.seleccionar(s)) {
			return true;
		}
		return false;
	}

	
}
