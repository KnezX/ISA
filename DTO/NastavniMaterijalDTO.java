public class NastavniMaterijalDTO {

	private string naziv;
	private string opis;
	private RealizacijaPredmeta realizacijaPredmeta;
	private TipNastavnogMaterijala tipNastavnogMaterijala;
	private Datoteka datoteka;
	private List<TerminNastave> terminNastaveLista;

	public NastavniMaterijalDTO(){
		super();
	}

	public NastavniMaterijalDTO(string naziv, string opis, RealizacijaPredmeta realizacijaPredmeta, TipNastavnogMaterijala tipNastavnogMaterijala, Datoteka datoteka, List<TerminNastave> terminNastaveLista){
		super();
		this.naziv = naziv;
		this.opis = opis;
		this.realizacijaPredmeta = realizacijaPredmeta;
		this.tipNastavnogMaterijala = tipNastavnogMaterijala;
		this.datoteka = datoteka;
		this.terminNastaveLista = terminNastaveLista;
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

	public RealizacijaPredmeta getRealizacijaPredmeta(){
		return this.realizacijaPredmeta;
	}
	public void setRealizacijaPredmeta(RealizacijaPredmeta realizacijaPredmeta){
		this.realizacijaPredmeta = realizacijaPredmeta;
	}

	public TipNastavnogMaterijala getTipNastavnogMaterijala(){
		return this.tipNastavnogMaterijala;
	}
	public void setTipNastavnogMaterijala(TipNastavnogMaterijala tipNastavnogMaterijala){
		this.tipNastavnogMaterijala = tipNastavnogMaterijala;
	}

	public Datoteka getDatoteka(){
		return this.datoteka;
	}
	public void setDatoteka(Datoteka datoteka){
		this.datoteka = datoteka;
	}

	public List<TerminNastave> getTerminNastaveLista(){
		return this.terminNastaveLista;
	}
	public void setTerminNastaveLista(List<TerminNastave> terminNastaveLista){
		this.terminNastaveLista = terminNastaveLista;
	}

}
