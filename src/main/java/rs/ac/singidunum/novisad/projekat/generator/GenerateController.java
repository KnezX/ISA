package rs.ac.singidunum.novisad.projekat.generator;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class GenerateController {
	
	public static void generateController(String className, ArrayList<AttributeInfo> attributes) {
        String serviceName = className.substring(0, 1).toLowerCase() + className.substring(1) + "Service";
        String dtoName = className + "DTO";
        
        try {
            File controllerFolder = new File("controller");
            if (!controllerFolder.exists()) controllerFolder.mkdir();

            File file = new File(controllerFolder, className + "Controller.java");
            FileWriter writer = new FileWriter(file);

            // 1. IMPORTI
            writer.write("package rs.ac.singidunum.novisad.primer5.controller;\n\n");
            writer.write("import org.springframework.beans.factory.annotation.Autowired;\n");
            writer.write("import org.springframework.http.HttpStatus;\n");
            writer.write("import org.springframework.http.ResponseEntity;\n");
            writer.write("import org.springframework.web.bind.annotation.*;\n");
            writer.write("import java.util.ArrayList;\n");
            writer.write("import java.util.List;\n");
            writer.write("import java.util.Optional;\n\n");

            // 2. ANOTACIJE I KLASA
            writer.write("@RestController\n");
            writer.write("@RequestMapping(path = \"/api/" + className.toLowerCase() + "i\")\n");
            writer.write("public class " + className + "Controller {\n\n");

            // 3. INJECT GLAVNOG SERVISA
            writer.write("    @Autowired\n");
            writer.write("    private " + className + "Service " + serviceName + ";\n\n");

            // 4. INJECT ZA RELACIJE (ManyToOne)
            for (AttributeInfo attr : attributes) {
                if (attr.getRelation().equals("ManyToOne")) {
                    String relServiceName = attr.getType().substring(0, 1).toLowerCase() + attr.getType().substring(1) + "Service";
                    writer.write("    @Autowired\n");
                    writer.write("    private " + attr.getType() + "Service " + relServiceName + ";\n");
                }
            }
            writer.write("\n");

            // 5. FIND ALL METODA
            writer.write("    @GetMapping(\"\")\n");
            writer.write("    public ResponseEntity<List<" + dtoName + ">> findAll() {\n");
            writer.write("        List<" + dtoName + "> dtos = new ArrayList<>();\n");
            writer.write("        for (" + className + " obj : this." + serviceName + ".findAll()) {\n");
            writer.write("            // OVDE TREBA DODATI POPUNJAVANJE KONSTRUKTORA\n");
            writer.write("        }\n");
            writer.write("        return new ResponseEntity<>(dtos, HttpStatus.OK);\n");
            writer.write("    }\n\n");

            // 6. FIND BY ID
            writer.write("    @GetMapping(\"/{id}\")\n");
            writer.write("    public ResponseEntity<" + dtoName + "> findById(@PathVariable(\"id\") Long id) {\n");
            writer.write("        Optional<" + className + "> data = this." + serviceName + ".findById(id);\n");
            writer.write("        return data.map(obj -> new ResponseEntity<>(new " + dtoName + "(), HttpStatus.OK))\n");
            writer.write("                   .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));\n");
            writer.write("    }\n\n");

            // 7. CREATE METODA
            writer.write("    @PostMapping(\"\")\n");
            writer.write("    public ResponseEntity<" + dtoName + "> create(@RequestBody " + dtoName + " dto) {\n");
            writer.write("        if (dto.getId() != null) {\n");
            writer.write("            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);\n");
            writer.write("        }\n");
            writer.write("        // Logika za cuvanje...\n");
            writer.write("        return new ResponseEntity<>(HttpStatus.CREATED);\n");
            writer.write("    }\n\n");

            writer.write("}\n");
            writer.close();
            System.out.println("Kontroler za " + className + " je generisan!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
