package web_based_systems;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.sparql.vocabulary.FOAF;
import org.apache.jena.vocabulary.VCARD;

public class ReadRDF {
    public static void main(String[] args) {

        // Create RDF model
        Model model = ModelFactory.createDefaultModel();

        // Path to Turtle file
        String file_path = "src/main/java/web_based_systems/Files/output.ttl";
        model.read(file_path, "TTL");

        // Print the whole model in Turtle format
        model.write(System.out, "TTL");

        // URI of Ivan's profile
        String ivan_profile_URI = "https://www.instagram.com/pupinoskii_";
        Resource ivan_profile = model.getResource(ivan_profile_URI);

        // Extract properties from Ivan's profile
        String full_name = ivan_profile.getProperty(VCARD.FN).getString();
        String email = ivan_profile.getProperty(VCARD.EMAIL).getString();
        String nickname = ivan_profile.getProperty(VCARD.NICKNAME).toString();
        int age = ivan_profile.getProperty(FOAF.age).getInt();
        String birthday = ivan_profile.getProperty(FOAF.birthday).getString();

        Resource friend = ivan_profile.getPropertyResourceValue(FOAF.knows);
        Resource country = ivan_profile.getPropertyResourceValue(VCARD.Country);
        Resource subject = ivan_profile.getPropertyResourceValue(FOAF.interest);

        // Print extracted properties
        System.out.println("\n--- Ivan's Profile ---");
        System.out.println("Full Name: " + full_name);
        System.out.println("Email: " + email);
        System.out.println("Nickname: " + nickname);
        System.out.println("Age: " + age);
        System.out.println("Birthday: " + birthday);

        System.out.println("\n--- Related Resources ---");
        System.out.println("Friend URI: " + friend.getURI());
        System.out.println("Country URI: " + country.getURI());
        System.out.println("Subject URI: " + subject.getURI());
    }
}
