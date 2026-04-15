package rs.ac.singidunum.novisad.projekat.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class TerminNastave {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private LocalDateTime pocetak;

	@Column(nullable = false)
	private LocalDateTime kraj;

	//Relacija: asocijacija
	@ManyToOne
	private tipNastave tipNastave;

	//Relacija: kompozicija
	@OneToMany(mappedBy = "terminNastave")
	private List<Angazovanje> angazovanjeLista;

	//Relacija: kompozicija
	@ManyToOne(optional = false)
	private RealizacijaPredmeta realizacijaPredmeta;

	//Relacija: asocijacija
	@ManyToOne(optional = false)
	private NastavniMaterijal nastavniMaterijal;

	public TerminNastave(){
		super();
	}

	public TerminNastave(Long id, LocalDateTime pocetak, LocalDateTime kraj, TipNastave tipNastave, List<Angazovanje> angazovanjeLista, RealizacijaPredmeta realizacijaPredmeta, NastavniMaterijal nastavniMaterijal) {
		super();
		this.id = id;
		this.pocetak = pocetak;
		this.kraj = kraj;
		this.tipNastave = tipNastave;
		this.angazovanjeLista = angazovanjeLista;
		this.realizacijaPredmeta = realizacijaPredmeta;
		this.nastavniMaterijal = nastavniMaterijal;
	}


	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public TipNastave getTipNastave() {
		return this.tipNastave;
	}

	public void setTipNastave(TipNastave tipNastave) {
		this.tipNastave = tipNastave;
	}

	public List<Angazovanje> getAngazovanjeLista() {
		return this.angazovanjeLista;
	}

	public void setAngazovanjeLista(List<Angazovanje> angazovanjeLista) {
		this.angazovanjeLista = angazovanjeLista;
	}

	public RealizacijaPredmeta getRealizacijaPredmeta() {
		return this.realizacijaPredmeta;
	}

	public void setRealizacijaPredmeta(RealizacijaPredmeta realizacijaPredmeta) {
		this.realizacijaPredmeta = realizacijaPredmeta;
	}

	public NastavniMaterijal getNastavniMaterijal() {
		return this.nastavniMaterijal;
	}

	public void setNastavniMaterijal(NastavniMaterijal nastavniMaterijal) {
		this.nastavniMaterijal = nastavniMaterijal;
	}


}
