package rs.ac.singidunum.novisad.projekat.generator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class GenerateModel {
	
	public static void generateModel(String className, ArrayList<AttributeInfo> attributes) {
		try {

			File modelFolder = new File("model");

			if (!modelFolder.exists()) {
				modelFolder.mkdir();
			}

			File fajlModel = new File(modelFolder, className + ".java");

			if (fajlModel.exists()) {
				fajlModel.delete();
			}

			FileWriter writer = new FileWriter(fajlModel);
			
			//Za importe
			writer.write("package rs.ac.singidunum.novisad.projekat.model;\n\n");
			writer.write("import jakarta.persistence.*;\n");
			writer.write("import java.util.List;\n\n");
			
			//@Entity anotacija i naziv klase
			writer.write("@Entity\n");
		    writer.write("public class " + className + " {\n\n");

		    for (AttributeInfo attribute : attributes) {
		    	
		    	if(attribute.getName() != null) {
		    		String finalType;
		    	    // 1) Provera za ID
			        if (attribute.isId()) {
			            writer.write("	@Id\n");
			            writer.write("	@GeneratedValue(strategy = GenerationType.IDENTITY)\n");
			            writer.write("	private " + attribute.getType() + " " + attribute.getName() + ";\n\n");
			        }
			        
			        // 2) Provera za anotacije i tipove podataka
			        else if (attribute.getRelation().equals("ManyToOne")) {
			        	writer.write("	//Relacija: " + attribute.getVrstaRelacije() +"\n");
			            writer.write("	@ManyToOne(optional = false)\n");
			            writer.write("	private " + attribute.getType() + " " + attribute.getName() + ";\n\n");
			        }
			        else if (attribute.getRelation().equals("OneToMany")) {
			        	writer.write("	//Relacija: " + attribute.getVrstaRelacije() +"\n");
			            writer.write("	@OneToMany(mappedBy = \"" + className.substring(0,1).toLowerCase() + className.substring(1) + "\")\n");
			            writer.write("	private " + attribute.getType() + " " + attribute.getName() + ";\n\n"); // Automatski pretvaramo u Listu
			
			        }
			        else if (attribute.getRelation().equals("OneToOne")) {
			        	writer.write("	//Relacija: " + attribute.getVrstaRelacije() +"\n");
			            writer.write("	@ManyToOne\n");
			            writer.write("	private " + attribute.getName() + " " + attribute.getName() + ";\n\n");
			        }
			        else {
			            // @Column ide samo ako NIJE relacija i NIJE Id
			            writer.write("	@Column(nullable = false)\n");
			            writer.write("	private " + attribute.getType() + " " + attribute.getName() + ";\n\n");
			        }

		    	}
		        
		    }

			// KONSTRUKTOR
			writer.write("	public " + className + "(){\n");
			writer.write("		super();\n");
			writer.write("	}\n");
			writer.write("\n");

			// KONSTRUKTOR SA PARAMETRIMA
			writer.write("	public " + className + "(");
			for(int i = 0; i<attributes.size();i++) {
				AttributeInfo attribute = attributes.get(i);
				writer.write(attribute.getType() + " " + attribute.getName().substring(0,1).toLowerCase() +  attribute.getName().substring(1));
				
				// Zared samo ako nije poslednji element
				if (i < attributes.size() - 1) {
					writer.write(", ");
				}
			}
			
			writer.write(") {\n");
			writer.write("		super();\n");
			for (AttributeInfo a : attributes) {
				writer.write("		this." + a.getName().substring(0,1).toLowerCase() +  a.getName().substring(1) + " = " + a.getName().substring(0,1).toLowerCase() +  a.getName().substring(1) + ";\n");
			}
			
			writer.write("	}\n\n");
			

			writer.write("\n");
			
			//GETTER-SETTER
			for (AttributeInfo attribute : attributes) {
				if(attribute.getName() !=null) {
					String capName = attribute.getName();
				    
				    // GETTER
				    writer.write("	public " + attribute.getType() + " get" + capName + "() {\n");
				    writer.write("		return this." + attribute.getName() + ";\n");
				    writer.write("	}\n\n");

				    // SETTER
				    writer.write("	public void set" + capName + "(" + attribute.getType() + " " + attribute.getName() + ") {\n");
				    writer.write("		this." + attribute.getName() + " = " + attribute.getName() + ";\n");
				    writer.write("	}\n\n");

				}
				
			}

			writer.write("\n");
			writer.write("}\n");
			
			

			writer.close();

			System.out.println("Fajl je napravljen.");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
