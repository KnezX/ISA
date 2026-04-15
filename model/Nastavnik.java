package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Nastavnik {

	@Column(nullable = false)
	private string biografija;

	//Relacija: kompozicija
	@ManyToOne
	private angazovanje angazovanje;

	//Relacija: kompozicija
	@ManyToOne
	private zvanje zvanje;

	public Nastavnik(){
		super();
	}

	public Nastavnik(string biografija, Angazovanje angazovanje, Zvanje zvanje) {
		super();
		this.biografija = biografija;
		this.angazovanje = angazovanje;
		this.zvanje = zvanje;
	}


	public string getBiografija() {
		return this.biografija;
	}

	public void setBiografija(string biografija) {
		this.biografija = biografija;
	}

	public Angazovanje getAngazovanje() {
		return this.angazovanje;
	}

	public void setAngazovanje(Angazovanje angazovanje) {
		this.angazovanje = angazovanje;
	}

	public Zvanje getZvanje() {
		return this.zvanje;
	}

	public void setZvanje(Zvanje zvanje) {
		this.zvanje = zvanje;
	}


}
