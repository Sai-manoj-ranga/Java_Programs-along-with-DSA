package com.files;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class ReadFile1 extends Exception {
	
	//For creating the Folder in a Desktop.
	public static void main(String[] args) throws IOException, InterruptedException{
		File  f1=new File("S:\\sai manoj\\files");
		f1.mkdir();
		
		//create the file-1 in the folder
		File f2=new File(f1, "file1.txt");
		f2.createNewFile();
		
		//Writing the data into the file
		PrintWriter pw=new PrintWriter(f2);
		pw.println("Hi Sai Manoj Ranga");
		pw.println("Your Interview is Successfully Completed");
		pw.println("You will get a mail of it next week");
		//Refresh the page file
		pw.flush();
		
		//Created another file
		File f3=new File(f1, "file2.txt");
		f3.createNewFile();
		PrintWriter pw1=new PrintWriter(f3);
		pw1.println("Hi Sai Manoj Ranga");
		pw1.println("You are selected and the offer letter is iniated");
		pw1.println("You will get the details by Tommorow and we are happy to invite you");
		pw1.flush();
		
		//Used for reading the both files
		FileReader fr=new FileReader(f2);
		BufferedReader br=new BufferedReader(fr);
		String line=br.readLine();
		while(line!=null) {
			System.out.println(line);
			Thread.sleep(1000);
			line=br.readLine();
		}
		FileReader fre=new FileReader(f3);
		BufferedReader br1=new BufferedReader(fre);
		String l=br1.readLine();
		while(l!=null) {
			System.out.println(l);
			//used to cause an interrupt for a certain time 
			Thread.sleep(5000);
			l=br1.readLine();
		}
	}

}
