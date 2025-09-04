package footballManagerApplication;

public class Team {
	private static final int maxTeamSize = 22;

	private String shortName;
	private String fullName;
	private double totalValue;
	private int size;

	// Constructor
	public Team(String shortName, String fullName, double totalValue, int size) {
		this.shortName = shortName;
		this.fullName = fullName;
		this.size=size;
		this.totalValue=totalValue;
		}
	// toString method
   
    public String toString() {
        return "short name: "+ this.shortName
        		+ "\n full name: " + this.fullName
        		+ "\n total value: " + this.totalValue
        		+ "\n size of team: "+ this.size;
    }

    // Getter for maxTeamSize
    public static int getMaxTeamSize() {
        return maxTeamSize;
    }

	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public double getTotalValue() {
		return totalValue;
	}

	public void setTotalValue(double totalValue) {
		this.totalValue = totalValue;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
	 public void updateTotalValue(double valueChange) {
	        totalValue += valueChange;
	    }

}
