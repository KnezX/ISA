public class TipZvanjaDTO {

	private string naziv;
	private Zvanje zvanje;

	public TipZvanjaDTO(){
		super();
	}

	public TipZvanjaDTO(string naziv, Zvanje zvanje){
		super();
		this.naziv = naziv;
		this.zvanje = zvanje;
	}

	public string getNaziv(){
		return this.naziv;
	}
	public void setNaziv(string naziv){
		this.naziv = naziv;
	}

	public Zvanje getZvanje(){
		return this.zvanje;
	}
	public void setZvanje(Zvanje zvanje){
		this.zvanje = zvanje;
	}

}
