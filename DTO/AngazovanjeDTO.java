public class AngazovanjeDTO {

	private LocalDateTime pocetak;
	private LocalDateTime kraj;
	private TerminNastave terminNastave;
	private RealizacijaPredmeta realizacijaPredmeta;
	private TipAngazovanja tipAngazovanja;
	private Nastavnik nastavnik;

	public AngazovanjeDTO(){
		super();
	}

	public AngazovanjeDTO(LocalDateTime pocetak, LocalDateTime kraj, TerminNastave terminNastave, RealizacijaPredmeta realizacijaPredmeta, TipAngazovanja tipAngazovanja, Nastavnik nastavnik){
		super();
		this.pocetak = pocetak;
		this.kraj = kraj;
		this.terminNastave = terminNastave;
		this.realizacijaPredmeta = realizacijaPredmeta;
		this.tipAngazovanja = tipAngazovanja;
		this.nastavnik = nastavnik;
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

	public TerminNastave getTerminNastave(){
		return this.terminNastave;
	}
	public void setTerminNastave(TerminNastave terminNastave){
		this.terminNastave = terminNastave;
	}

	public RealizacijaPredmeta getRealizacijaPredmeta(){
		return this.realizacijaPredmeta;
	}
	public void setRealizacijaPredmeta(RealizacijaPredmeta realizacijaPredmeta){
		this.realizacijaPredmeta = realizacijaPredmeta;
	}

	public TipAngazovanja getTipAngazovanja(){
		return this.tipAngazovanja;
	}
	public void setTipAngazovanja(TipAngazovanja tipAngazovanja){
		this.tipAngazovanja = tipAngazovanja;
	}

	public Nastavnik getNastavnik(){
		return this.nastavnik;
	}
	public void setNastavnik(Nastavnik nastavnik){
		this.nastavnik = nastavnik;
	}

}
