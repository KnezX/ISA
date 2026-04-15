public class NastavnikDTO {

	private string biografija;
	private Angazovanje angazovanje;
	private Zvanje zvanje;

	public NastavnikDTO(){
		super();
	}

	public NastavnikDTO(string biografija, Angazovanje angazovanje, Zvanje zvanje){
		super();
		this.biografija = biografija;
		this.angazovanje = angazovanje;
		this.zvanje = zvanje;
	}

	public string getBiografija(){
		return this.biografija;
	}
	public void setBiografija(string biografija){
		this.biografija = biografija;
	}

	public Angazovanje getAngazovanje(){
		return this.angazovanje;
	}
	public void setAngazovanje(Angazovanje angazovanje){
		this.angazovanje = angazovanje;
	}

	public Zvanje getZvanje(){
		return this.zvanje;
	}
	public void setZvanje(Zvanje zvanje){
		this.zvanje = zvanje;
	}

}
