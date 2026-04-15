package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class NastavniMaterijal {

	@Column(nullable = false)
	private string naziv;

	@Column(nullable = false)
	private string opis;

	//Relacija: kompozicija
	@ManyToOne(optional = false)
	private RealizacijaPredmeta realizacijaPredmeta;

	//Relacija: asocijacija
	@ManyToOne
	private tipNastavnogMaterijala tipNastavnogMaterijala;

	//Relacija: agregacija
	@ManyToOne
	private datoteka datoteka;

	//Relacija: asocijacija
	@OneToMany(mappedBy = "nastavniMaterijal")
	private List<TerminNastave> terminNastaveLista;

	public NastavniMaterijal(){
		super();
	}

	public NastavniMaterijal(string naziv, string opis, RealizacijaPredmeta realizacijaPredmeta, TipNastavnogMaterijala tipNastavnogMaterijala, Datoteka datoteka, List<TerminNastave> terminNastaveLista) {
		super();
		this.naziv = naziv;
		this.opis = opis;
		this.realizacijaPredmeta = realizacijaPredmeta;
		this.tipNastavnogMaterijala = tipNastavnogMaterijala;
		this.datoteka = datoteka;
		this.terminNastaveLista = terminNastaveLista;
	}


	public string getNaziv() {
		return this.naziv;
	}

	public void setNaziv(string naziv) {
		this.naziv = naziv;
	}

	public string getOpis() {
		return this.opis;
	}

	public void setOpis(string opis) {
		this.opis = opis;
	}

	public RealizacijaPredmeta getRealizacijaPredmeta() {
		return this.realizacijaPredmeta;
	}

	public void setRealizacijaPredmeta(RealizacijaPredmeta realizacijaPredmeta) {
		this.realizacijaPredmeta = realizacijaPredmeta;
	}

	public TipNastavnogMaterijala getTipNastavnogMaterijala() {
		return this.tipNastavnogMaterijala;
	}

	public void setTipNastavnogMaterijala(TipNastavnogMaterijala tipNastavnogMaterijala) {
		this.tipNastavnogMaterijala = tipNastavnogMaterijala;
	}

	public Datoteka getDatoteka() {
		return this.datoteka;
	}

	public void setDatoteka(Datoteka datoteka) {
		this.datoteka = datoteka;
	}

	public List<TerminNastave> getTerminNastaveLista() {
		return this.terminNastaveLista;
	}

	public void setTerminNastaveLista(List<TerminNastave> terminNastaveLista) {
		this.terminNastaveLista = terminNastaveLista;
	}


}
