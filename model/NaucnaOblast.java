package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class NaucnaOblast {

	@Column(nullable = false)
	private string naziv;

	//Relacija: asocijacija
	@ManyToOne
	private zvanje zvanje;

	public NaucnaOblast(){
		super();
	}

	public NaucnaOblast(string naziv, Zvanje zvanje) {
		super();
		this.naziv = naziv;
		this.zvanje = zvanje;
	}


	public string getNaziv() {
		return this.naziv;
	}

	public void setNaziv(string naziv) {
		this.naziv = naziv;
	}

	public Zvanje getZvanje() {
		return this.zvanje;
	}

	public void setZvanje(Zvanje zvanje) {
		this.zvanje = zvanje;
	}


}
