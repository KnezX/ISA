package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class TipAngazovanja {

	@Column(nullable = false)
	private string naziv;

	//Relacija: asocijacija
	@ManyToOne
	private angazovanje angazovanje;

	public TipAngazovanja(){
		super();
	}

	public TipAngazovanja(string naziv, Angazovanje angazovanje) {
		super();
		this.naziv = naziv;
		this.angazovanje = angazovanje;
	}


	public string getNaziv() {
		return this.naziv;
	}

	public void setNaziv(string naziv) {
		this.naziv = naziv;
	}

	public Angazovanje getAngazovanje() {
		return this.angazovanje;
	}

	public void setAngazovanje(Angazovanje angazovanje) {
		this.angazovanje = angazovanje;
	}


}
