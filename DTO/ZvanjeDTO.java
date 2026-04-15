public class ZvanjeDTO {

	private LocalDateTime datumIzbora;
	private LocalDateTime datumPrestanka;
	private Nastavnik nastavnik;
	private TipZvanja tipZvanja;
	private NaucnaOblast naucnaOblast;

	public ZvanjeDTO(){
		super();
	}

	public ZvanjeDTO(LocalDateTime datumIzbora, LocalDateTime datumPrestanka, Nastavnik nastavnik, TipZvanja tipZvanja, NaucnaOblast naucnaOblast){
		super();
		this.datumIzbora = datumIzbora;
		this.datumPrestanka = datumPrestanka;
		this.nastavnik = nastavnik;
		this.tipZvanja = tipZvanja;
		this.naucnaOblast = naucnaOblast;
	}

	public LocalDateTime getDatumIzbora(){
		return this.datumIzbora;
	}
	public void setDatumIzbora(LocalDateTime datumIzbora){
		this.datumIzbora = datumIzbora;
	}

	public LocalDateTime getDatumPrestanka(){
		return this.datumPrestanka;
	}
	public void setDatumPrestanka(LocalDateTime datumPrestanka){
		this.datumPrestanka = datumPrestanka;
	}

	public Nastavnik getNastavnik(){
		return this.nastavnik;
	}
	public void setNastavnik(Nastavnik nastavnik){
		this.nastavnik = nastavnik;
	}

	public TipZvanja getTipZvanja(){
		return this.tipZvanja;
	}
	public void setTipZvanja(TipZvanja tipZvanja){
		this.tipZvanja = tipZvanja;
	}

	public NaucnaOblast getNaucnaOblast(){
		return this.naucnaOblast;
	}
	public void setNaucnaOblast(NaucnaOblast naucnaOblast){
		this.naucnaOblast = naucnaOblast;
	}

}
