public class TipAngazovanjaDTO {

	private string naziv;
	private Angazovanje angazovanje;

	public TipAngazovanjaDTO(){
		super();
	}

	public TipAngazovanjaDTO(string naziv, Angazovanje angazovanje){
		super();
		this.naziv = naziv;
		this.angazovanje = angazovanje;
	}

	public string getNaziv(){
		return this.naziv;
	}
	public void setNaziv(string naziv){
		this.naziv = naziv;
	}

	public Angazovanje getAngazovanje(){
		return this.angazovanje;
	}
	public void setAngazovanje(Angazovanje angazovanje){
		this.angazovanje = angazovanje;
	}

}
