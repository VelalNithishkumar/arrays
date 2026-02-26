package com.javaintro;

public class Kabbadi {
static int villageId;
static String villageName;
int jerseyNo;
String playerName;

	public static void main(String[] args) {
System.out.println("welcome");
villageId=62;
villageName="thallavalasa";
Kabbadi p1=new Kabbadi();

Kabbadi p2=new Kabbadi();
Kabbadi p3=new Kabbadi();
Kabbadi p4=new Kabbadi();
Kabbadi p5=new Kabbadi();
Kabbadi p6=new Kabbadi();
p1.jerseyNo=22;
p1.playerName="nithish";
p2.jerseyNo=45;
p2.playerName="syam";

System.out.println(villageId);
System.out.println(villageName);
System.out.println(p1.jerseyNo);
System.out.println(p1.playerName);
System.out.println(p2.jerseyNo);
	}

}