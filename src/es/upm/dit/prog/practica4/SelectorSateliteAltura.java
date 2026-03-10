package es.upm.dit.prog.practica4;

public class SelectorSateliteAltura implements SelectorSatelite{
	
	private double amin;
	private double amax;
	
	public SelectorSateliteAltura(double amin, double amax) {
		this.amin = amin;
		this.amax = amax;
	}
	
	public boolean seleccionar(Satelite s) {
		if(s != null && this.amin <= s.getPos().getAltura() && this.amax > s.getPos().getAltura()) {
			return true;
		}
		return false;
	}
}
