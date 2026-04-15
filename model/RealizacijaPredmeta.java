package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class RealizacijaPredmeta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private string id;

	//Relacija: kompozicija
	@OneToMany(mappedBy = "realizacijaPredmeta")
	private List<TerminNastave> terminNastaveLista;

	//Relacija: kompozicija
	@OneToMany(mappedBy = "realizacijaPredmeta")
	private List<NastavniMaterijal> nastavniMaterijalLista;

	//Relacija: kompozicija
	@OneToMany(mappedBy = "realizacijaPredmeta")
	private List<Angazovanje> angazovanjeLista;

	public RealizacijaPredmeta(){
		super();
	}

	public RealizacijaPredmeta(string id, List<TerminNastave> terminNastaveLista, List<NastavniMaterijal> nastavniMaterijalLista, List<Angazovanje> angazovanjeLista) {
		super();
		this.id = id;
		this.terminNastaveLista = terminNastaveLista;
		this.nastavniMaterijalLista = nastavniMaterijalLista;
		this.angazovanjeLista = angazovanjeLista;
	}


	public string getId() {
		return this.id;
	}

	public void setId(string id) {
		this.id = id;
	}

	public List<TerminNastave> getTerminNastaveLista() {
		return this.terminNastaveLista;
	}

	public void setTerminNastaveLista(List<TerminNastave> terminNastaveLista) {
		this.terminNastaveLista = terminNastaveLista;
	}

	public List<NastavniMaterijal> getNastavniMaterijalLista() {
		return this.nastavniMaterijalLista;
	}

	public void setNastavniMaterijalLista(List<NastavniMaterijal> nastavniMaterijalLista) {
		this.nastavniMaterijalLista = nastavniMaterijalLista;
	}

	public List<Angazovanje> getAngazovanjeLista() {
		return this.angazovanjeLista;
	}

	public void setAngazovanjeLista(List<Angazovanje> angazovanjeLista) {
		this.angazovanjeLista = angazovanjeLista;
	}


}
