/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/
/*
    File: KpopGroup.java
    Date: Mar 17, 2025
 Purpose: Represents a Kpop group with details such as name, debut year, 
          number of members, company, and popularity score. Includes methods 
          for comparison and formatted output.
  Author: Tanushka Nandanapalli
*/
/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

public class KpopGroup implements Comparable<KpopGroup>{
    
    // Instance variables representing the attributes of a Kpop group
    private String name; // Name of the group
    private int debutYear; // The year the group debuted
    private int memberCount; // Number of members in the group
    private String company; // Entertainment company managing the group
    private int popularityScore; // Popularity score of the group
    
    // Default constructor initializing attributes to default values
    public KpopGroup() {
        name = ""; // Default name
        debutYear = 0; // Default debut year
        memberCount = 0; // Default member count
        company = ""; // Default company
        popularityScore = 0; // Default popularity score
    }
    
    // Parameterized constructor to initialize attributes with specific values
    public KpopGroup (String name, int debutYear, int memberCount, String company, int popularityScore) {
        this.name = name; // Assign name
        this.debutYear = debutYear; // Assign debut year
        this.memberCount = memberCount; // Assign member count
        this.company = company; // Assign company
        this.popularityScore = popularityScore; // Assign popularity score
    }
    
    // Getters for each attribute to allow external access
    public String getName() {
        return name; // Returns the group's name
    }
    
    public int getDebutYear() {
        return debutYear; // Returns the debut year
    }
    
    public int getMemberCount() {
        return memberCount; // Returns the number of members
    }
    
    public String getCompany() {
        return company; // Returns the company name
    }
    
    public int getPopularityScore() {
        return popularityScore; // Returns the popularity score
    }
    
    // Setters for each attribute to allow modification
    public void setName(String name) {
        this.name = name; // Sets the group's name
    }
    
    public void setDebutYear (int debutYear) {
        this.debutYear = debutYear; // Sets the debut year
    }
    
    public void setMemberCount (int memberCount) {
        this.memberCount = memberCount; // Sets the number of members
    }
    
    public void setCompany (String company) {
        this.company = company; // Sets the company name
    }
    
    public void setPopularityScore (int popularityScore) {
        this.popularityScore = popularityScore; // Sets the popularity score
    }
    
    @Override
    public int compareTo(KpopGroup other) {
        // Compares groups first by popularity score, then debut year, and finally name
        if (this.popularityScore != other.popularityScore) {
            return Integer.compare(this.popularityScore, other.popularityScore);
        }
        if(this.debutYear != other.debutYear) {
            return Integer.compare(this.debutYear, other.debutYear);
        }
        return this.name.compareTo(other.name);
    }
    
    @Override
    public String toString() {
        // Returns a formatted string representing the group information
        return String.format("%-20s %-10s %-10s %-20s %10s%n", name, debutYear, memberCount, company, popularityScore);
    }
    
    // Converts group information into a compact string format for encryption or storage
    public String toStringForEncrypt() {
        return name + "|" + debutYear + "|" + memberCount + "|" + company + "|" + popularityScore;
    }
}
