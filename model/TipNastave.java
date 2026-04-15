package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class TipNastave {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private string naziv;

	//Relacija: asocijacija
	@ManyToOne
	private terminNastave terminNastave;

	public TipNastave(){
		super();
	}

	public TipNastave(Long id, string naziv, TerminNastave terminNastave) {
		super();
		this.id = id;
		this.naziv = naziv;
		this.terminNastave = terminNastave;
	}


	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public string getNaziv() {
		return this.naziv;
	}

	public void setNaziv(string naziv) {
		this.naziv = naziv;
	}

	public TerminNastave getTerminNastave() {
		return this.terminNastave;
	}

	public void setTerminNastave(TerminNastave terminNastave) {
		this.terminNastave = terminNastave;
	}


}
