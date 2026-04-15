package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Angazovanje {

	@Column(nullable = false)
	private LocalDateTime pocetak;

	@Column(nullable = false)
	private LocalDateTime kraj;

	//Relacija: kompozicija
	@ManyToOne(optional = false)
	private TerminNastave terminNastave;

	//Relacija: kompozicija
	@ManyToOne(optional = false)
	private RealizacijaPredmeta realizacijaPredmeta;

	//Relacija: asocijacija
	@ManyToOne
	private tipAngazovanja tipAngazovanja;

	//Relacija: kompozicija
	@ManyToOne
	private nastavnik nastavnik;

	public Angazovanje(){
		super();
	}

	public Angazovanje(LocalDateTime pocetak, LocalDateTime kraj, TerminNastave terminNastave, RealizacijaPredmeta realizacijaPredmeta, TipAngazovanja tipAngazovanja, Nastavnik nastavnik) {
		super();
		this.pocetak = pocetak;
		this.kraj = kraj;
		this.terminNastave = terminNastave;
		this.realizacijaPredmeta = realizacijaPredmeta;
		this.tipAngazovanja = tipAngazovanja;
		this.nastavnik = nastavnik;
	}


	public LocalDateTime getPocetak() {
		return this.pocetak;
	}

	public void setPocetak(LocalDateTime pocetak) {
		this.pocetak = pocetak;
	}

	public LocalDateTime getKraj() {
		return this.kraj;
	}

	public void setKraj(LocalDateTime kraj) {
		this.kraj = kraj;
	}

	public TerminNastave getTerminNastave() {
		return this.terminNastave;
	}

	public void setTerminNastave(TerminNastave terminNastave) {
		this.terminNastave = terminNastave;
	}

	public RealizacijaPredmeta getRealizacijaPredmeta() {
		return this.realizacijaPredmeta;
	}

	public void setRealizacijaPredmeta(RealizacijaPredmeta realizacijaPredmeta) {
		this.realizacijaPredmeta = realizacijaPredmeta;
	}

	public TipAngazovanja getTipAngazovanja() {
		return this.tipAngazovanja;
	}

	public void setTipAngazovanja(TipAngazovanja tipAngazovanja) {
		this.tipAngazovanja = tipAngazovanja;
	}

	public Nastavnik getNastavnik() {
		return this.nastavnik;
	}

	public void setNastavnik(Nastavnik nastavnik) {
		this.nastavnik = nastavnik;
	}


}
