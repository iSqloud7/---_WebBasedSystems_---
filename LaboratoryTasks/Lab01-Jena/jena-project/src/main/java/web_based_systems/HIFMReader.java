package web_based_systems;

import org.apache.jena.rdf.model.*;
import org.apache.jena.vocabulary.RDFS;
import java.util.*;

public class HIFMReader {
    public static void main(String[] args) {

        // Requirement 18–20: Create RDF model
        Model model = ModelFactory.createDefaultModel();

        // Path to HIFM Turtle dataset
        String file_path = "src/main/java/web_based_systems/Files/hifm-dataset.ttl";
        model.read(file_path, "TTL");

        // Print the entire model in Turtle format
        System.out.println("\n=== Entire RDF Model in Turtle Format ===\n");
        model.write(System.out, "TTL");

        // Requirement 22: Extract all drug names
        List<String> all_drug_names = new ArrayList<>();
        ResIterator all_drugs = model.listResourcesWithProperty(RDFS.label);
        while (all_drugs.hasNext()) {
            Resource drug = all_drugs.next();
            String name = drug.getProperty(RDFS.label).getString();
            all_drug_names.add(name);
        }

        Collections.sort(all_drug_names);
        System.out.println("\n=== All Drug Names (" + all_drug_names.size() + ") ===");
        for (String drug_name : all_drug_names) {
            System.out.println("• " + drug_name);
        }

        // Requirement 22: Extract unique drug names
        Set<String> all_unique_drug_names = new TreeSet<>();
        ResIterator all_unique_drugs = model.listResourcesWithProperty(RDFS.label);
        while (all_unique_drugs.hasNext()) {
            Resource unique_drug = all_unique_drugs.next();
            Statement statement = unique_drug.getProperty(RDFS.label);
            if (statement != null) {
                all_unique_drug_names.add(statement.getString());
            }
        }

        System.out.println("\n=== Unique Drug Names (" + all_unique_drug_names.size() + ") ===");
        for (String unique_drug_name : all_unique_drug_names) {
            System.out.println("• " + unique_drug_name);
        }

        // Requirement 23: Select a specific drug
        String selectedDrugName23 = "Paracetamol";
        ResIterator drugIterator23 = model.listResourcesWithProperty(RDFS.label, selectedDrugName23);

        if (!drugIterator23.hasNext()) {
            System.out.println("\nDrug \"" + selectedDrugName23 + "\" not found!");
            return;
        }

        Resource selectedDrug23 = drugIterator23.nextResource();

        // Print all properties of the selected drug
        System.out.println("\n=== Properties of " + selectedDrugName23 + " ===");
        StmtIterator stmtIterator23 = selectedDrug23.listProperties();
        while (stmtIterator23.hasNext()) {
            Statement statement23 = stmtIterator23.next();
            RDFNode object23 = statement23.getObject();
            String pred23 = statement23.getPredicate().getLocalName();

            if (object23.isResource()) {
                System.out.println(pred23 + " → " + object23.asResource().getURI());
            } else {
                System.out.println(pred23 + " → " + object23);
            }
        }

        // Requirement 24: Handle similar drugs
        String hifmNS24 = "http://purl.org/net/hifm/ontology#";
        Property similarTo24 = model.createProperty(hifmNS24 + "similarTo");
        StmtIterator stmtIteratorSimilar24 = selectedDrug23.listProperties(similarTo24);

        Set<String> similarDrugNames24 = new TreeSet<>();
        while (stmtIteratorSimilar24.hasNext()) {
            RDFNode node24 = stmtIteratorSimilar24.nextStatement().getObject();
            if (!node24.isResource()) continue;
            Resource similarDrug24 = node24.asResource();
            Statement labelStmt24 = similarDrug24.getProperty(RDFS.label);
            String name24 = (labelStmt24 != null) ? labelStmt24.getString() : similarDrug24.getURI();
            similarDrugNames24.add(name24);
        }

        System.out.println("\n=== Drugs with Similar Functions to " + selectedDrugName23 + " ===");
        for (String name24 : similarDrugNames24) {
            System.out.println("• " + name24);
        }

        // Requirement 25: Print price of the selected drug
        Property priceProp25 = model.createProperty(hifmNS24 + "refPriceWithVAT");
        Statement priceStmt25 = selectedDrug23.getProperty(priceProp25);
        String selectedDrugPrice25 = (priceStmt25 != null) ? priceStmt25.getDouble() + " USD" : "N/A";
        System.out.println("\n" + selectedDrugName23 + " Price: " + selectedDrugPrice25);

        // Print similar drugs with their prices
        StmtIterator stmtIteratorSimilarPrice25 = selectedDrug23.listProperties(similarTo24);
        Set<String> printedDrugs25 = new HashSet<>();
        System.out.println("\n=== Similar Drugs with Prices ===");
        while (stmtIteratorSimilarPrice25.hasNext()) {
            RDFNode node25 = stmtIteratorSimilarPrice25.nextStatement().getObject();
            if (!node25.isResource()) continue;

            Resource similarDrug25 = node25.asResource();
            Statement labelStmt25 = similarDrug25.getProperty(RDFS.label);
            Statement priceStmt25Inner = similarDrug25.getProperty(priceProp25);

            String name25 = (labelStmt25 != null) ? labelStmt25.getString() : similarDrug25.getURI();
            if (printedDrugs25.contains(name25)) continue;
            printedDrugs25.add(name25);

            String price25 = (priceStmt25Inner != null) ? priceStmt25Inner.getDouble() + " USD" : "N/A";
            System.out.println("• " + name25 + " → " + price25);
        }

        System.out.println("\n=== End of Output ===\n");
    }
}
