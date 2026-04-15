public class TerminNastaveDTO {

	private Long id;
	private LocalDateTime pocetak;
	private LocalDateTime kraj;
	private TipNastave tipNastave;
	private List<Angazovanje> angazovanjeLista;
	private RealizacijaPredmeta realizacijaPredmeta;
	private NastavniMaterijal nastavniMaterijal;

	public TerminNastaveDTO(){
		super();
	}

	public TerminNastaveDTO(Long id, LocalDateTime pocetak, LocalDateTime kraj, TipNastave tipNastave, List<Angazovanje> angazovanjeLista, RealizacijaPredmeta realizacijaPredmeta, NastavniMaterijal nastavniMaterijal){
		super();
		this.id = id;
		this.pocetak = pocetak;
		this.kraj = kraj;
		this.tipNastave = tipNastave;
		this.angazovanjeLista = angazovanjeLista;
		this.realizacijaPredmeta = realizacijaPredmeta;
		this.nastavniMaterijal = nastavniMaterijal;
	}

	public Long getId(){
		return this.id;
	}
	public void setId(Long id){
		this.id = id;
	}

	public LocalDateTime getPocetak(){
		return this.pocetak;
	}
	public void setPocetak(LocalDateTime pocetak){
		this.pocetak = pocetak;
	}

	public LocalDateTime getKraj(){
		return this.kraj;
	}
	public void setKraj(LocalDateTime kraj){
		this.kraj = kraj;
	}

	public TipNastave getTipNastave(){
		return this.tipNastave;
	}
	public void setTipNastave(TipNastave tipNastave){
		this.tipNastave = tipNastave;
	}

	public List<Angazovanje> getAngazovanjeLista(){
		return this.angazovanjeLista;
	}
	public void setAngazovanjeLista(List<Angazovanje> angazovanjeLista){
		this.angazovanjeLista = angazovanjeLista;
	}

	public RealizacijaPredmeta getRealizacijaPredmeta(){
		return this.realizacijaPredmeta;
	}
	public void setRealizacijaPredmeta(RealizacijaPredmeta realizacijaPredmeta){
		this.realizacijaPredmeta = realizacijaPredmeta;
	}

	public NastavniMaterijal getNastavniMaterijal(){
		return this.nastavniMaterijal;
	}
	public void setNastavniMaterijal(NastavniMaterijal nastavniMaterijal){
		this.nastavniMaterijal = nastavniMaterijal;
	}

}
