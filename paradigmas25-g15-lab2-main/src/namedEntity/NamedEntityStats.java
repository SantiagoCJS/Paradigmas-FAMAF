package namedEntity;

import java.util.*;
import java.util.stream.*;
import namedEntity.topic.Topic;

public class NamedEntityStats {

    private static final Set<String> SUBCLASS_LABELS = Set.of("Name", "LastName", "Title", 
                                                              "Country", "City", "Address");


    private static final Map<String, String> MAIN_CATEGORY_BY_SUBCLASS = Map.of(
        "Name", "Person",
        "LastName", "Person",
        "Title", "Person",
        "Country", "Location",
        "City", "Location",
        "Address", "Location"
    );

    
    public static void printNamedEntityStats(List<NamedEntity> entities) {
        // Computar frecuencias por nombre
        Map<String, Integer> nameCount = entities.stream()
            .collect(Collectors.toMap(
                NamedEntity::getName,
                NamedEntity::getFrequency,
                Integer::sum,
                TreeMap::new
            ));

        // Computar frecuencias por clase y subclase
        Map<String, Integer> classCount = new TreeMap<>();
        Map<String, Integer> subClassCount = new TreeMap<>();
        Map<String, Integer> topicCategoryCount = new TreeMap<>();
        Map<String, Integer> topicSubcategoryCount = new TreeMap<>();

        for (Map.Entry<String, Integer> entry : nameCount.entrySet()) {
            String name = entry.getKey();
            int freq = entry.getValue();
            
            String category = entities.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst()
                .map(NamedEntity::getCategory)
                .orElse("OtherEntity");

            if (SUBCLASS_LABELS.contains(category)) {
                subClassCount.merge(category, freq, Integer::sum);
                String mainCategory = MAIN_CATEGORY_BY_SUBCLASS.get(category);
                classCount.merge(mainCategory, freq, Integer::sum);
            } else {
                classCount.merge(category, freq, Integer::sum);
                subClassCount.merge("NoSubcategory", freq, Integer::sum);
            }
        }

        // Imprimir tabla detallada
        String format = "%-30s %-15s %-15s %-15s %-15s %10s";
        System.out.println("\n== Entidades Nombradas Detalle ==");
        System.out.printf(format + "%n", "Nombre", "Categoría","Subcategoría", "Tema","Subtema", "Frecuencia");
        System.out.println(String.join("", Collections.nCopies(85, "-")));

        nameCount.forEach((name, freq) -> {
            Optional<NamedEntity> optEntity = entities.stream()
            .filter(e -> e.getName().equals(name))
            .findFirst();

            String category = optEntity.map(NamedEntity::getCategory).orElse("OtherEntity");
            String subcategory = SUBCLASS_LABELS.contains(category)
                ? category : "NoSubcategory";
            Topic topic = optEntity.map(NamedEntity::getTopic).orElse(null);
            String topicCat = topic.getCategory();
            String topicSub = topic.getSubcategory() == null ? "NoSubtopic" : topic.getSubcategory();
            topicCategoryCount.merge(topicCat, freq, Integer::sum);
            topicSubcategoryCount.merge(topicCat + "." + topicSub, freq, Integer::sum);

            System.out.printf(format + "%n", name, category, subcategory, topicCat, topicSub, freq);
        });


        // Imprimir resumen por clase
        System.out.println("\n== Resumen por Clase ==");
        System.out.printf("%-25s %10s%n", "Clase", "Frecuencia");
        System.out.println(String.join("", Collections.nCopies(38, "-")));
        classCount.forEach((clazz, freq) ->
            System.out.printf("%-25s %10d%n", clazz, freq)
        );
        topicCategoryCount.forEach((tcat, freq) ->
            System.out.printf("%-25s %10d%n", tcat, freq)
        );
        
    
        // Imprimir resumen por subclase
        System.out.println("\n== Resumen por Subclase ==");
        System.out.printf("%-25s %10s%n", "Subclase", "Frecuencia");
        System.out.println(String.join("", Collections.nCopies(38, "-")));
        subClassCount.forEach((sub, freq) ->
            System.out.printf("%-25s %10d%n", sub, freq)
        );
        topicSubcategoryCount.forEach((tsub, freq) ->
            System.out.printf("%-25s %10d%n", tsub, freq)
        );

        System.out.println("\n");

    }

}

