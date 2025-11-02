package web_based_systems;

import org.apache.jena.rdf.model.*;
import org.apache.jena.sparql.vocabulary.FOAF;
import org.apache.jena.vocabulary.VCARD;

public class Main {
    public static void main(String[] args) {

        // Create RDF model
        Model model = ModelFactory.createDefaultModel();

        // Namespaces
        String instagram_namespace = "https://www.instagram.com/";
        String country_namespace = "https://www.countries.org/";
        String topics_namespace = "https://www.topics.org/";
        String organizations_namespace = "https://www.organizations.org/";

        // Resources
        Resource ivan_profile = model.createResource(instagram_namespace + "pupinoskii_");
        Resource friend = model.createResource(instagram_namespace + "isqloud7");
        Resource country = model.createResource(country_namespace + "Macedonia");
        Resource subject = model.createResource(topics_namespace + "web-based-systems");
        Resource faculty = model.createResource(organizations_namespace + "FINKI");

        // Add properties to Ivan's profile
        ivan_profile.addProperty(VCARD.FN, "Ivan Pupinoski");
        ivan_profile.addProperty(VCARD.EMAIL, "ivanpupinoski03@gmail.com");
        ivan_profile.addProperty(VCARD.NICKNAME, "ivKeeX");
        ivan_profile.addProperty(FOAF.age, model.createTypedLiteral(22));
        ivan_profile.addProperty(FOAF.birthday, "07.07.2003");
        ivan_profile.addProperty(FOAF.knows, friend);
        ivan_profile.addProperty(VCARD.Country, country);
        ivan_profile.addProperty(FOAF.interest, subject);
        ivan_profile.addProperty(VCARD.ORG, faculty);

        // Add properties to other resources
        friend.addProperty(VCARD.FN, "Bla Bla");
        country.addProperty(FOAF.member, "Macedonian");
        subject.addProperty(VCARD.NICKNAME, "WBS");
        faculty.addProperty(FOAF.focus, "IT World");

        // Print statements one by one
        System.out.println("Printing with model.listStatements():");
        StmtIterator iterator = model.listStatements();
        while (iterator.hasNext()) {
            Statement statement = iterator.nextStatement();

            String subject_str = statement.getSubject().toString();
            String predicate_str = statement.getPredicate().toString();
            String object_str = statement.getObject().isLiteral()
                    ? "\"" + statement.getObject().toString() + "\""
                    : statement.getObject().toString();

            System.out.println(subject_str + " - " + predicate_str + " - " + object_str);
        }

        // Print the model in different formats
        System.out.println("\nPrinting with model.write(), in RDF/XML:");
        model.write(System.out, "RDF/XML");

        System.out.println("\nPrinting with model.write(), in Pretty RDF/XML:");
        model.write(System.out, "RDF/XML-ABBREV");

        System.out.println("\nPrinting with model.write(), in N-Triples:");
        model.write(System.out, "N-TRIPLES");

        System.out.println("\nPrinting with model.write(), in Turtle:");
        model.write(System.out, "TURTLE");
    }
}
