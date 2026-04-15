package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class RegistrovaniKorisnik {

	@Column(nullable = false)
	private string ime;

	@Column(nullable = false)
	private string jmbg;

	@Column(nullable = false)
	private string korisnickoIme;

	@Column(nullable = false)
	private string lozinka;

	//Relacija: asocijacija
	@ManyToOne
	private pravoPristupa pravoPristupa;

	public RegistrovaniKorisnik(){
		super();
	}

	public RegistrovaniKorisnik(string ime, string jmbg, string korisnickoIme, string lozinka, PravoPristupa pravoPristupa) {
		super();
		this.ime = ime;
		this.jmbg = jmbg;
		this.korisnickoIme = korisnickoIme;
		this.lozinka = lozinka;
		this.pravoPristupa = pravoPristupa;
	}


	public string getIme() {
		return this.ime;
	}

	public void setIme(string ime) {
		this.ime = ime;
	}

	public string getJmbg() {
		return this.jmbg;
	}

	public void setJmbg(string jmbg) {
		this.jmbg = jmbg;
	}

	public string getKorisnickoIme() {
		return this.korisnickoIme;
	}

	public void setKorisnickoIme(string korisnickoIme) {
		this.korisnickoIme = korisnickoIme;
	}

	public string getLozinka() {
		return this.lozinka;
	}

	public void setLozinka(string lozinka) {
		this.lozinka = lozinka;
	}

	public PravoPristupa getPravoPristupa() {
		return this.pravoPristupa;
	}

	public void setPravoPristupa(PravoPristupa pravoPristupa) {
		this.pravoPristupa = pravoPristupa;
	}


}
