package com.javaintro;

public class Cricket {
	static int villageId;
	static String villageName;
	int jerseyNo;
	String playerName;

	public static void main(String[] args) {
		System.out.println("hii team");
		Cricket player1 = new Cricket();
		Cricket player2 = new Cricket();

          villageId=22;
          villageName="thallavalasa";
         player1.jerseyNo=333;
          player1.playerName="nithish";
          player2.jerseyNo=222;
          player2.playerName="kappa";
          System.out.println("VillageId:"+villageId);
          System.out.println("villageName:"+villageName);
          System.out.println("Jersey:"+player1.jerseyNo);
          System.out.println("PlayerName:"+player1.playerName);
          System.out.println("JerseyNo:"+player2.jerseyNo);
          System.out.println("PlayerName:"+player2.playerName);
          
	}

}
