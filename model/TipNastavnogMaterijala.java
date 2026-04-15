package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class TipNastavnogMaterijala {

	@Column(nullable = false)
	private string naziv;

	//Relacija: asocijacija
	@ManyToOne
	private nastavniMaterijal nastavniMaterijal;

	public TipNastavnogMaterijala(){
		super();
	}

	public TipNastavnogMaterijala(string naziv, NastavniMaterijal nastavniMaterijal) {
		super();
		this.naziv = naziv;
		this.nastavniMaterijal = nastavniMaterijal;
	}


	public string getNaziv() {
		return this.naziv;
	}

	public void setNaziv(string naziv) {
		this.naziv = naziv;
	}

	public NastavniMaterijal getNastavniMaterijal() {
		return this.nastavniMaterijal;
	}

	public void setNastavniMaterijal(NastavniMaterijal nastavniMaterijal) {
		this.nastavniMaterijal = nastavniMaterijal;
	}


}
