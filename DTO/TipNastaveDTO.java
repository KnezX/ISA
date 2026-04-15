public class TipNastaveDTO {

	private Long id;
	private string naziv;
	private TerminNastave terminNastave;

	public TipNastaveDTO(){
		super();
	}

	public TipNastaveDTO(Long id, string naziv, TerminNastave terminNastave){
		super();
		this.id = id;
		this.naziv = naziv;
		this.terminNastave = terminNastave;
	}

	public Long getId(){
		return this.id;
	}
	public void setId(Long id){
		this.id = id;
	}

	public string getNaziv(){
		return this.naziv;
	}
	public void setNaziv(string naziv){
		this.naziv = naziv;
	}

	public TerminNastave getTerminNastave(){
		return this.terminNastave;
	}
	public void setTerminNastave(TerminNastave terminNastave){
		this.terminNastave = terminNastave;
	}

}
