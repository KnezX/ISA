package rs.ac.singidunum.novisad.projekat.generator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class GenerateRepository {
	
	public static void generateRepository(String className, ArrayList<AttributeInfo> attributes) {
        String classNameRep = className + "Repository";
        
        // Pronalazenje tipa ID-a (default je Long ako se ne nadje)
        String idType = "Long";
        for (AttributeInfo attr : attributes) {
            if (attr.isId()) {
                idType = attr.getType();
                break; // Nasli smo ID, mozemo izaci iz petlje
            }
        }

        try {
            File repoFolder = new File("repository");

            if (!repoFolder.exists()) {
                repoFolder.mkdir();
            }

            File fajlRepo = new File(repoFolder, classNameRep + ".java");

            if (fajlRepo.exists()) {
                fajlRepo.delete();
            }

            FileWriter writer = new FileWriter(fajlRepo);
            
            // IMPORTI
            writer.write("import org.springframework.stereotype.Repository;\n");
            writer.write("import org.springframework.data.repository.CrudRepository;\n");
            writer.write("\n");

            // DEFINICIJA INTERFEJSA
            writer.write("@Repository \n");
            writer.write("public interface " + classNameRep + " extends CrudRepository<" + className + ", " + idType + "> {\n");
            writer.write("\n");
            writer.write("}\n");
            
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
