public class TipNastavnogMaterijalaDTO {

	private string naziv;
	private NastavniMaterijal nastavniMaterijal;

	public TipNastavnogMaterijalaDTO(){
		super();
	}

	public TipNastavnogMaterijalaDTO(string naziv, NastavniMaterijal nastavniMaterijal){
		super();
		this.naziv = naziv;
		this.nastavniMaterijal = nastavniMaterijal;
	}

	public string getNaziv(){
		return this.naziv;
	}
	public void setNaziv(string naziv){
		this.naziv = naziv;
	}

	public NastavniMaterijal getNastavniMaterijal(){
		return this.nastavniMaterijal;
	}
	public void setNastavniMaterijal(NastavniMaterijal nastavniMaterijal){
		this.nastavniMaterijal = nastavniMaterijal;
	}

}
