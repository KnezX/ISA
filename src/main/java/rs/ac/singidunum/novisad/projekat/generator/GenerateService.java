package rs.ac.singidunum.novisad.projekat.generator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class GenerateService {
	
	public static void generateServise(String className, ArrayList<AttributeInfo> attributes) {

		String classNameService = className + "Service";
		String repoName = className.substring(0, 1).toLowerCase() + className.substring(1) + "Repository";
		
		// Pronalazenje tipa ID-a
		String idType = "Long";
		for (AttributeInfo attr : attributes) {
			if (attr.isId()) {
				idType = attr.getType();
				break;
			}
		}

		try {
			File serviceFolder = new File("service");
			if (!serviceFolder.exists()) {
				serviceFolder.mkdir();
			}

			File fajlService = new File(serviceFolder, classNameService + ".java");

			if (fajlService.exists()) {
				fajlService.delete();
			}

			FileWriter writer = new FileWriter(fajlService);
			
			// PAKET I IMPORTI
			writer.write("import org.springframework.stereotype.Service;\n");
			writer.write("import org.springframework.beans.factory.annotation.Autowired;\n");
			writer.write("import java.util.Optional;\n");
			writer.write("import java.util.List;\n\n");

			// KLASA
			writer.write("@Service\n");
			writer.write("public class " + classNameService + " {\n\n");

			// REPOSITORY INJECTION
			writer.write("	@Autowired\n");
			writer.write("	private " + className + "Repository " + repoName + ";\n\n");

			// SAVE
			writer.write("	public " + className + " save(" + className + " entity) {\n");
			writer.write("		return this." + repoName + ".save(entity);\n");
			writer.write("	}\n\n");

			// FIND ALL
			writer.write("	public Iterable<" + className + "> findAll() {\n");
			writer.write("		return this." + repoName + ".findAll();\n");
			writer.write("	}\n\n");

			// FIND BY ID 
			writer.write("	public Optional<" + className + "> findById(" + idType + " id) {\n");
			writer.write("		return this." + repoName + ".findById(id);\n");
			writer.write("	}\n\n");

			// DELETE BY ID
			writer.write("	public void deleteById(" + idType + " id) {\n");
			writer.write("		this." + repoName + ".deleteById(id);\n");
			writer.write("	}\n\n");

			// KONSTRUKTORI I GET/SET
			writer.write("	public " + classNameService + "() {\n		super();\n	}\n\n");

			writer.write("	public " + classNameService + "(" + className + "Repository repository) {\n");
			writer.write("		this." + repoName + " = repository;\n	}\n\n");

			// GETTER ZA REPO
			writer.write("	public " + className + "Repository get" + className + "Repository() {\n");
			writer.write("		return this." + repoName + ";\n	}\n\n");

			writer.write("}\n");
			writer.close();
			
			System.out.println("Service " + classNameService + " je generisan.");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
