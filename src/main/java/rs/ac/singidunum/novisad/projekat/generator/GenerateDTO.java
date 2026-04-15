package rs.ac.singidunum.novisad.projekat.generator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GenerateDTO {
	
	public static void generateDTO(String className, ArrayList<AttributeInfo> attributes) {
        
        String classNameDTO = className + "DTO";
        try {
            File modelFolder = new File("DTO");
            if (!modelFolder.exists()) {
                modelFolder.mkdir();
            }

            File fajlModel = new File(modelFolder, classNameDTO + ".java");
            if (fajlModel.exists()) {
                fajlModel.delete();
            }

            FileWriter writer = new FileWriter(fajlModel);
            writer.write("public class " + classNameDTO + " {\n\n");
            
            // POLJA
            for (AttributeInfo attr : attributes) {
                writer.write("	private " + attr.getType() + " " + attr.getName() + ";\n");
            }
            writer.write("\n");

            // KONSTRUKTOR BEZ PARAMETARA
            writer.write("	public " + classNameDTO + "(){\n");
            writer.write("		super();\n");
            writer.write("	}\n\n");

            // KONSTRUKTOR SA PARAMETRIMA
            writer.write("	public " + classNameDTO + "(");
            for (int i = 0; i < attributes.size(); i++) {
                AttributeInfo attr = attributes.get(i);
                writer.write(attr.getType() + " " + attr.getName());
                if (i < attributes.size() - 1) {
                    writer.write(", ");
                }
            }
            writer.write("){\n");
            writer.write("		super();\n");
            for (AttributeInfo attr : attributes) {
                writer.write("		this." + attr.getName() + " = " + attr.getName() + ";\n");
            }
            writer.write("	}\n\n");
            
            // GETTER-SETTER
            for (AttributeInfo attr : attributes) {
            	if(attr.getName() != null) {
            		String capitalized = attr.getName().substring(0, 1).toUpperCase() + attr.getName().substring(1);
                    
                    // Getter
                    writer.write("	public " + attr.getType() + " get" + capitalized + "(){\n");
                    writer.write("		return this." + attr.getName() + ";\n");
                    writer.write("	}\n");

                    // Setter
                    writer.write("	public void set" + capitalized + "(" + attr.getType() + " " + attr.getName() + "){\n");
                    writer.write("		this." + attr.getName() + " = " + attr.getName() + ";\n");
                    writer.write("	}\n\n");
            	} 
            }

            writer.write("}\n");
            writer.close();
            System.out.println("DTO fajl napravljen: " + classNameDTO);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
