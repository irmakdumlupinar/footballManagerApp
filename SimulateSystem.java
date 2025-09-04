package footballManagerApplication;

import java.util.ArrayList;
import java.util.Scanner;

public class SimulateSystem {

	public static void main(String[] args) {
		System.out.println(" -----WELCOME TO FOOTBALL MANAGER APPLİCATİON-----");
		TransferBoard transferBoard = new TransferBoard();
		Scanner scanner = new Scanner(System.in);
		 System.out.println("\n   INFORMATİON ON TEAMS");
	        for (Team team : transferBoard.getTeams()) {
	            System.out.println("team name: "+ team.getShortName() +
	            		"\nteam total value: " + team.getTotalValue() 
	            		+ "\nteam size:  " + team.getSize());
	            System.out.println("**************");
	        }

	        System.out.println("\n   INFORMATİON ON TEAMLESS PLAYERS ");
	        boolean foundTeamlessPlayers = false;
	        for (Player player : transferBoard.getPlayers()) {
	            if (player.getCurrentTeam() == null) {
	                System.out.println(player.getName());
	                foundTeamlessPlayers = true;
	            }
	        }
	        if (!foundTeamlessPlayers) {
	            System.out.println("No teamless players found.");
	        }
		int choice;
		boolean exit = false;
		while (!exit) {
			System.out.println("\nFootball Manager System Menu:");
			System.out.println("1- List all Players in the system.");
			System.out.println("2- List all Teams in the system.");
			System.out.println("3- List all teamless players.");
			System.out.println("4- Establish a contract between a player and a team.");
			System.out.println("5- Terminate the existing contract between a player and a team.");
			System.out.println("6- Exit");
			System.out.print("Enter your choice: ");
			choice = scanner.nextInt();
			scanner.nextLine();
			switch (choice) {
			case 1:
				System.out.println("Players in the system:");
				for (Player player : transferBoard.getPlayers()) {
                    System.out.println(player.getName());
                }
                break;
				
			case 2:
				System.out.println("Teams in the system:");
				for (Team team : transferBoard.getTeams()) {
					System.out.println(team.getShortName());
				}
				break;
			case 3:
				System.out.println("Teamless players:");
				boolean foundTeamlessPlayer = false;
				for (Player player : transferBoard.getPlayers()) {
					if (player.getCurrentTeam() == null) {
						System.out.println(player.getName());
						foundTeamlessPlayers = true;
					}
				}
				if (!foundTeamlessPlayers) {
					System.out.println("No teamless players found.");
				}
				break;
			case 4:
				System.out.println("Establishing a contract between a player and a team:");
			    System.out.print("Enter player name: ");
			    String playerName = scanner.nextLine();
			    System.out.print("Enter team name: ");
			    String teamName = scanner.nextLine();
			    System.out.print("Enter contract type (Permanent/Rented): ");
			    String contractType = scanner.nextLine();
			    System.out.print("Enter contract value: ");
			    double contractValue = scanner.nextDouble();
			    scanner.nextLine(); // Consume newline character

			    String contractResult = transferBoard.makeContract(playerName, teamName, contractType, contractValue);
			    System.out.println(contractResult);
				break;
			case 5:
				 System.out.println("Terminating the existing contract between a player and a team:");
				    System.out.print("Enter player name: ");
				    String terminatePlayerName = scanner.nextLine();
				    System.out.print("Enter team name: ");
				    String terminateTeamName = scanner.nextLine();

				    transferBoard.terminateContract(terminatePlayerName, terminateTeamName);
				    System.out.println("Contract terminated successfully.");
				    break;
			case 6:
				 System.out.println("\n   INFORMATİON ON TEAMS");
			        for (Team team : transferBoard.getTeams()) {
			            System.out.println("team name: "+ team.getShortName() +
			            		"\nteam total value: " + team.getTotalValue() 
			            		+ "\nteam size:  " + team.getSize());
			            System.out.println("**************");
			        }

			        System.out.println("\n   INFORMATİON ON TEAMLESS PLAYERS ");
			        boolean foundTeamlessPlayerss = false;
			        for (Player player : transferBoard.getPlayers()) {
			            if (player.getCurrentTeam() == null) {
			                System.out.println(player.getName());
			                foundTeamlessPlayers = true;
			            }
			        }
			        if (!foundTeamlessPlayers) {
			            System.out.println("No teamless players found.");
			        }
			        System.out.print("Information complete ---> ");
			     	System.out.println("* EXCİTED PROGRAM *");
				exit = true;
				break;
			default:
				System.out.println("Invalid choice. Please try again.");
			}
			

		}
		
	}

}
