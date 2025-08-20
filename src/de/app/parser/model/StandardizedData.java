package de.app.parser.model;

public class StandardizedData {
    private String id;
    private String location;
    
    public StandardizedData() {
		this.id = "";
		this.location = "";
	}

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
