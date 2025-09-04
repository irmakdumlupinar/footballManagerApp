package footballManagerApplication;

import java.util.ArrayList;

public class TransferBoard {
	private ArrayList<Contract> contracts;
	private ArrayList<Player> players;
	private ArrayList<Team> teams;

	// Constructor
	public TransferBoard() {
		contracts = new ArrayList<>();
		players = new ArrayList<>();
		teams = new ArrayList<>();
		populatePlayers();
		populateTeams();
	}

	// Method to populate players
	public void populatePlayers() {
		players.add(new Player("Muslera", 1, "Goalkeeper"));
		players.add(new Player("Kaan", 22, "Defence"));
		players.add(new Player("Toreira", 34, "Midfielder"));
		players.add(new Player("Icardi", 99, "Forward"));
		players.add(new Player("Kerem", 7, "Milfield"));
		players.add(new Player("Abdulkerim", 17, "Defence"));
		players.add(new Player("Oliveira", 20, "Milfield"));
		players.add(new Player("Mertens", 10, "Milfield"));
		players.add(new Player("Bakambu", 9, "Forward"));
		players.add(new Player("Nellson", 4, "Defence"));
		players.add(new Player("Boey", 2, "Defence"));

	}

	// Method to populate teams
	public void populateTeams() {
		teams.add(new Team("Galatasaray", "GS", 340000, 19));
		teams.add(new Team("Fenerbahce", "FB", 350000, 20));
		teams.add(new Team("Bekiştaş", "BJK", 320000, 21));
		teams.add(new Team("Trabzonspor", "TS", 310000, 15));
		teams.add(new Team("Ankaragücü", "ANK", 300000, 14));
		teams.add(new Team("Başakşehir", "BSK", 290000, 18));
		teams.add(new Team("Karagümrük", "KGM", 280000, 22));

	}
	// Method to establish a contract between a player and a team
    public String makeContract(String playerName, String teamName, String contractType, double contractValue) {
        Player player = findPlayer(playerName);
        if (player == null)
            return "Unknown Player";

        Team team = findTeam(teamName);
        if (team == null)
            return "Unknown Team";

        if (team.getSize() >= Team.getMaxTeamSize())
            return "Exceeding MaxNum Players";

        for (Contract contract : contracts) {
            if (contract.getPlayer() == player && contract.getTeam() == team)
                return "Existing Contract";

            if (contract.getPlayer() == player && contract.getType().equals("Rented"))
                return "Contract Not Possible";
        }

        if (player.getCurrentTeam() == null && !contractType.equals("Permanent"))
            return "Invalid Contract Type";
        
        if (player.getCurrentTeam() != null)
            terminateContract(playerName, player.getCurrentTeam().getFullName());



        Contract contract = new Contract(player, team, contractType, contractValue);
        contracts.add(contract);

        player.setCurrentTeam(team);
        if (contractType.equals("Permanent"))
            player.setPreviousTeam(player.getCurrentTeam());
        else
            player.setPreviousTeam(null);

        team.setSize(team.getSize() + 1);
        
        team.updateTotalValue(contractValue);

        return "Successfully Contracted";
    }
    public void terminateContract(String playerName, String teamName) {
        Player player = findPlayer(playerName);
        if (player == null)
            return;

        Team team = findTeam(teamName);
        if (team == null)
            return;

        for (int i = 0; i < contracts.size(); i++) {
            Contract contract = contracts.get(i);
            if (contract.getPlayer() == player && contract.getTeam() == team) {
                contracts.remove(i);

                if (contract.getType().equals("Rented")) {
                    player.setCurrentTeam(player.getPreviousTeam());
                    player.setPreviousTeam(null);
                } else {
                    player.setCurrentTeam(null);
                }

                team.setSize(team.getSize() - 1);
                team.updateTotalValue(-contract.getValue());
                return;
            }
        }
    }

    // Helper method to find a player by name
    private Player findPlayer(String playerName) {
    	 int index = 0;
    	    while (index < players.size()) {
    	        Player player = players.get(index);
    	        if (player.getName().equals(playerName))
    	            return player;
    	        index++;
    	    }
    	    return null;
    }

    // Helper method to find a team by name
    private Team findTeam(String teamName) {
        int index = 0;
    	while (index < teams.size()) {
            Team team = teams.get(index);
            if (team.getFullName().equals(teamName))
                return team;
            index++;
        }
        return null;
    }

	public ArrayList<Contract> getContracts() {
		return contracts;
	}

	public void setContracts(ArrayList<Contract> contracts) {
		this.contracts = contracts;
	}

	public ArrayList<Player> getPlayers() {
		return players;
	}

	public void setPlayers(ArrayList<Player> players) {
		this.players = players;
	}

	public ArrayList<Team> getTeams() {
		return teams;
	}

	public void setTeams(ArrayList<Team> teams) {
		this.teams = teams;
	}
}
