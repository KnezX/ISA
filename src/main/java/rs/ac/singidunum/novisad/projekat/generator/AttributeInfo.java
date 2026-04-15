package rs.ac.singidunum.novisad.projekat.generator;

public class AttributeInfo {
	
	private String type;
	private String name; 
	private boolean isId;
	private String relation;
	private String vrstaRelacije;
	
	
	public AttributeInfo() {
		super();
	}
	
	public AttributeInfo(String type, String name, boolean isId, String relation, String vrstaRelacije) {
		super();
		this.type = type;
		this.name = name;
		this.isId = isId;
		this.relation = relation;
		this.vrstaRelacije = vrstaRelacije;
	}
	// Pomocna metoda koja mi treba u GenerateModel
    public boolean hasRelation() {
        return relation != null && !relation.equalsIgnoreCase("none");
    }
	
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean isId() {
		return isId;
	}
	public void setId(boolean isId) {
		this.isId = isId;
	}
	public String getRelation() {
		return relation;
	}
	public void setRelation(String relation) {
		this.relation = relation;
	}

	public String getVrstaRelacije() {
		return vrstaRelacije;
	}

	public void setVrstaRelacije(String vrstaRelacije) {
		this.vrstaRelacije = vrstaRelacije;
	}
	
	
	
}
