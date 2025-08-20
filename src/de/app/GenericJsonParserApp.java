package de.app;

import de.app.parser.GenericJsonGenerator;
import de.app.parser.GenericParser;
import de.app.parser.model.StandardizedData;

public class GenericJsonParserApp {

	public static void main(String[] args) {
		
		System.out.println("--------------- JSON to Data --------------------\n");
		GenericParser genericParser = new GenericParser();
        StandardizedData dataA = new StandardizedData();
        StandardizedData dataB = new StandardizedData();
		try {
			
			// Process Customer A
			dataA = genericParser.parse("message/customerA_data.json", "mapping/customerA_map.json");
			
			// Process Customer B
			dataB = genericParser.parse("message/customerB_data.json", "mapping/customerB_map.json");
		} catch (Exception e) {
			System.out.println(e);
		}
        
		System.out.println("Customer A ID: " + dataA.getId() + ", Location: " + dataA.getLocation());
        System.out.println("Customer B ID: " + dataB.getId() + ", Location: " + dataB.getLocation());
        
        
        
        /* ------------------------------ From data to JSON ---------------------------------- */
        System.out.println("\n\n--------------- Data to JSON --------------------\n");
        
        try {
        	// --- DATA WE HAVE ---
        	GenericJsonGenerator generator = new GenericJsonGenerator();
        	
            // Let's create a standardized object in our system
            StandardizedData myData = new StandardizedData();
            myData.setId("XYZ-123");
            myData.setLocation("Building-42");

            // --- GENERATE JSON FOR CUSTOMER A ---
            System.out.println("## Generating JSON for Customer A ##");
            String customerA_json = generator.generate(myData, "mapping/customerA_map.json");
            System.out.println("Output for A: " + customerA_json);
            // Expected Output: {"deviceInfo":{"site":"Building-42","deviceId":"XYZ-123"}}

            System.out.println("\n");

            // --- GENERATE JSON FOR CUSTOMER B ---
            System.out.println("## Generating JSON for Customer B ##");
            // Let's use different data for Customer B
            StandardizedData anotherData = new StandardizedData();
            anotherData.setId("ABC-987");
            anotherData.setLocation("Floor-3-Rack-5");
            
            String customerB_json = generator.generate(anotherData, "mapping/customerB_map.json");
            System.out.println("Output for B: " + customerB_json);
            // Expected Output: {"asset_identifier":"ABC-987","meta":{"geo":{"placement":"Floor-3-Rack-5"}}}
        } catch (Exception e) {
			System.out.println("Generator error : " + e);
        }
        
        
        
	}
}
