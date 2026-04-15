package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class PravoPristupa {

	@Column(nullable = false)
	private LocalDateTime datumKreiranja;

	@Column(nullable = false)
	private LocalDateTime datumBrisanja;

	//Relacija: asocijacija
	@ManyToOne
	private datoteka datoteka;

	//Relacija: asocijacija
	@ManyToOne
	private registrovaniKorisnik registrovaniKorisnik;

	public PravoPristupa(){
		super();
	}

	public PravoPristupa(LocalDateTime datumKreiranja, LocalDateTime datumBrisanja, Datoteka datoteka, RegistrovaniKorisnik registrovaniKorisnik) {
		super();
		this.datumKreiranja = datumKreiranja;
		this.datumBrisanja = datumBrisanja;
		this.datoteka = datoteka;
		this.registrovaniKorisnik = registrovaniKorisnik;
	}


	public LocalDateTime getDatumKreiranja() {
		return this.datumKreiranja;
	}

	public void setDatumKreiranja(LocalDateTime datumKreiranja) {
		this.datumKreiranja = datumKreiranja;
	}

	public LocalDateTime getDatumBrisanja() {
		return this.datumBrisanja;
	}

	public void setDatumBrisanja(LocalDateTime datumBrisanja) {
		this.datumBrisanja = datumBrisanja;
	}

	public Datoteka getDatoteka() {
		return this.datoteka;
	}

	public void setDatoteka(Datoteka datoteka) {
		this.datoteka = datoteka;
	}

	public RegistrovaniKorisnik getRegistrovaniKorisnik() {
		return this.registrovaniKorisnik;
	}

	public void setRegistrovaniKorisnik(RegistrovaniKorisnik registrovaniKorisnik) {
		this.registrovaniKorisnik = registrovaniKorisnik;
	}


}
