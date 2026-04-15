package rs.ac.singidunum.novisad.projekat;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;

import rs.ac.singidunum.novisad.projekat.generator.AttributeInfo;
import rs.ac.singidunum.novisad.projekat.generator.GenerateDTO;
import rs.ac.singidunum.novisad.projekat.generator.GenerateModel;

public class App {
	
	public static String calculateType(String tip, String kardinalnost) {
		String tipAtributa;
		if(tip.equals("date")) {
			tipAtributa = "LocalDateTime";
		}else if(tip.equals("long")){
			tipAtributa = "Long";
		}
		else {
			tipAtributa = tip;
		}
		if (kardinalnost != null && kardinalnost.equals("OneToMany")) {
			tipAtributa = "List<" + tipAtributa + ">";
		}
		return tipAtributa;
	}
	
	public static String calculateName(String ime, String kardinalnost) {
		String imeAtributa = ime.substring(0,1).toLowerCase()+ ime.substring(1);
		if (kardinalnost != null && kardinalnost.equals("OneToMany")) {
			imeAtributa = imeAtributa + "Lista";
		}
		return imeAtributa;
	}
	
	

	public static void main(String[] args) {

		Gson gson = new Gson();

		// Ovo je try-with-resources i on automatski zatvara JSON fajl ne moram ja rucno da zatvaram
		try (FileReader reader = new FileReader("model.json")) {
			// Citamo JSON u mapu
			Map<String, Object> root = gson.fromJson(reader, Map.class);
			
			// Uzimamo listu pod kljucem "Klase"
			List<Map<String, Object>> klase = (List<Map<String, Object>>) root.get("Klase");

			if (klase == null) {
				System.out.println("Nisam nasao ni jednu klasu");
				return;
			}
			// ovde pravimo listu koju prosledjujemo generatorima
			ArrayList<AttributeInfo> atributiZaGenerator = new ArrayList<AttributeInfo>();
			
			for (Map<String, Object> klasa : klase) {
				String nazivKlase = (String) klasa.get("Klasa");
				
				atributiZaGenerator.removeAll(atributiZaGenerator);
							
				//Pakujem obicne atribute
				List<Map<String, Object>> atributi = (List<Map<String,Object>>)klasa.get("Atributi");
				System.out.println(klasa.get("Klasa") + " ima atributa " + atributi.size());
				if (atributi != null) {
					for (Map<String, Object> atribut : atributi) {
						boolean isId = false;
						if (atribut.containsKey("anotacije")){
							
							List<Map<String, Object>> anotacije = (List<Map<String,Object>>)atribut.get("anotacije");
//							System.out.println(anotacije.size() + " afasafas");
							for(Map<String, Object> anotacija : anotacije) {
								for(String kljuc : anotacija.keySet()) {
									System.out.println("Ovo je kljuc mape " + kljuc);
								}
								if (anotacija.get("anotacija").equals("@Id")) {

									isId = true;
								}
							}
						}
						
						atributiZaGenerator.add(
							new AttributeInfo( calculateType(atribut.get("tip").toString(),null),
										       calculateName(atribut.get("ime").toString(),null),
											   isId,
											   "@Column",
											   null // nema vrstu relacije
											  ));
					}
				}
				
				//Pakujemo relacije
				List<Map<String, Object>> relacije = (List<Map<String, Object>>) klasa.get("Relacije");
				if (relacije != null) {
					for (Map<String, Object> relacija : relacije) {
						String tipAtributa;
						atributiZaGenerator.add(
								new AttributeInfo( calculateType(relacija.get("Povezana Klasa").toString(),relacija.get("Tip").toString()),
												   calculateName(relacija.get("Povezana Klasa").toString(),relacija.get("Tip").toString()),
												   false, // nema Id
												   relacija.get("Tip").toString(),
												   relacija.get("Vrsta").toString()
											    ));
					}
				}
				
				
				GenerateDTO.generateDTO(nazivKlase, atributiZaGenerator);
				GenerateModel.generateModel(nazivKlase, atributiZaGenerator);
				
			}
		} catch (IOException e) {
			System.err.println("Greskaaa nema model.json");
		}

	}
}
