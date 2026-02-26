package com.javaintro;
import java.util.Scanner;

public class Studentresults {
	int english;
	int telugu;
	int maths;
	int science;
	int social;

	void calculateResult(int eng, int tel, int mat, int sci, int soc){
english=eng;
telugu=tel;
maths=mat;
science=sci;
social=soc;
     int total =english+telugu+maths+science+social;
     double average=total/5.0;
     System.out.println(".............student results");
     System.out.println("English marks:"+ english );
     System.out.println("Telugu marks:"+telugu);
     System.out.println("Maths marks:"+maths);
     System.out.println("Science marks:"+science);
     System.out.println("Social marls :"+social);
     System.out.println("Total marks :"+total);
     System.out.println("Average marks:"+average);
	}

	public static void main(String[] args) {
     Scanner sc =new Scanner(System.in);
     System.out.println("Enter english marks:");
     int eng =sc.nextInt();
     System.out.println("Enter telugu marks :");
     int tel=sc.nextInt();
     System.out.println("Enter maths marks:");
     int mat=sc.nextInt();
     System.out.println("Enter science Marks:");
     int sci =sc.nextInt();
     System.out.println("Enter social marks :");
     int soc =sc.nextInt();
Studentresults saa =new Studentresults();
saa.calculateResult(eng,tel,mat,sci,soc);
sc.close();
	
	}

}
