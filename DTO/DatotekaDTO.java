public class DatotekaDTO {

	private string naziv;
	private string opis;
	private string url;
	private NastavniMaterijal nastavniMaterijal;
	private PravoPristupa pravoPristupa;

	public DatotekaDTO(){
		super();
	}

	public DatotekaDTO(string naziv, string opis, string url, NastavniMaterijal nastavniMaterijal, PravoPristupa pravoPristupa){
		super();
		this.naziv = naziv;
		this.opis = opis;
		this.url = url;
		this.nastavniMaterijal = nastavniMaterijal;
		this.pravoPristupa = pravoPristupa;
	}

	public string getNaziv(){
		return this.naziv;
	}
	public void setNaziv(string naziv){
		this.naziv = naziv;
	}

	public string getOpis(){
		return this.opis;
	}
	public void setOpis(string opis){
		this.opis = opis;
	}

	public string getUrl(){
		return this.url;
	}
	public void setUrl(string url){
		this.url = url;
	}

	public NastavniMaterijal getNastavniMaterijal(){
		return this.nastavniMaterijal;
	}
	public void setNastavniMaterijal(NastavniMaterijal nastavniMaterijal){
		this.nastavniMaterijal = nastavniMaterijal;
	}

	public PravoPristupa getPravoPristupa(){
		return this.pravoPristupa;
	}
	public void setPravoPristupa(PravoPristupa pravoPristupa){
		this.pravoPristupa = pravoPristupa;
	}

}
