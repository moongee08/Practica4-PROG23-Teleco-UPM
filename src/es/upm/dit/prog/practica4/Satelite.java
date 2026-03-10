package es.upm.dit.prog.practica4;

import java.util.Objects;

public class Satelite {
	private String id;
	private Posicion pos;
	private long t;
	private Posicion pos0;
	private long t0;
	final static double ERROR_POS = 5;
	final static long SAFETY_TIME = 100;
	
	public Satelite(String id, Posicion pos, long t, Posicion pos0, long t0) {
		this.id = id;
		this.t = t;
		this.t0 = t0;
		if (pos == null) {
			this.pos = new Posicion(0,0,0);
		}
		
		else {
			this.pos = pos;
		}
		if (pos0 == null) {
			this.pos0 = new Posicion(0,0,0);
		}else {
			this.pos0 = pos0;
		}
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public Posicion getPos() {
		return pos;
	}
	public void setPos(Posicion pos) {
		this.pos = pos;
	}
	public long getT() {
		return t;
	}
	public void setT(long t) {
		this.t = t;
	}
	public Posicion getPos0() {
		return pos0;
	}
	public void setPos0(Posicion pos0) {
		this.pos0 = pos0;
	}
	public long getT0() {
		return t0;
	}
	public void setT0(long t0) {
		this.t0 = t0;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Satelite other = (Satelite) obj;
		return Objects.equals(id, other.id) && Objects.equals(pos, other.pos) && Objects.equals(pos0, other.pos0)
				&& t == other.t && t0 ==other.t0;
	}

	@Override
	public String toString() {
		return "Satelite [id=" + id + ", pos=" + pos + ", t=" + t + ", pos0=" + pos0 + ", t0=" + t0 + "]";
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	

	
	public void detectadoEn(Posicion pos, long t) {
		if(pos == null) return;
		else if(this.t == t)this.pos = pos;
		else {
			this.pos0 = this.pos;
			this.t0 = this.t;
			this.pos = pos;
			this.t = t;
		}
	}
	
	public void mueveHasta (long t) {
		if(this.t == t) return;
		Posicion newPosition = null;
		if(this.t == this.t0) {
			newPosition = this.pos;
		}else {
			double latitudVelocidad = (this.pos.getLatitud() - this.pos0.getLatitud())/(this.t - this.t0);
			double newLatitud = this.pos.getLatitud() +(t - this.t)*latitudVelocidad;
			double longitudVelocidad = (this.pos.getLongitud() - this.pos0.getLongitud())/(this.t - this.t0);
			double newLongitud = this.pos.getLongitud() + (t - this.t)*longitudVelocidad;
			double alturaVelocidad = (this.pos.getAltura() - this.pos0.getAltura())/(this.t - this.t0);
			double newAltura = this.pos.getAltura() + (t - this.t)*alturaVelocidad;
			newPosition = new Posicion(newLatitud,newLongitud,newAltura);
		}
		this.detectadoEn(newPosition, t);
	}
	
	public boolean isCompatible(Posicion p) {
		if(p == null) return false;
		return this.pos.distancia(p) < ERROR_POS;
	}
	
	public boolean enPeligro(Satelite otro) {
		if(otro == null) return false;
		if(this.isCompatible(otro.getPos())) return true;
		Satelite satel1 = otro;
		satel1.mueveHasta(otro.getT() + SAFETY_TIME);
		Satelite satel2 = this;
		satel2.mueveHasta(this.getT() + SAFETY_TIME);
		return satel1.isCompatible(satel2.getPos());
	}
}
