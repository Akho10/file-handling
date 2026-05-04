package filehandling;
import java.util.*;
import java.io.*;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
	
		
		System.out.println("Choose file operation below: ");
		System.out.println("1. Read file");
		System.out.println("2. Write to file");
		System.out.println("3. Append file");
		
	    int option = scanner.nextInt();
		scanner.nextLine();
		
		System.out.print("Please enter file name: ");
		String fileName = scanner.nextLine();
		
		switch(option) {
		case 1:
			
			read(fileName);
			break;
			
		case 2:
			System.out.print("Enter text to write to the file: ");
			String writeText = scanner.nextLine();
			write(fileName,writeText);
			break;
			
		case 3:
			System.out.print("Enter text to append to the file: ");
			String appendText = scanner.nextLine();
			append(fileName,appendText);
			break;
			
			default:
				System.out.print("Invalid option.");
		}
		scanner.close();

	}
	
	//read file
	public static void read(String fileName) {
		
		try {
			BufferedReader buffereader = new BufferedReader(new FileReader(fileName));
			String line;
			
			System.out.println("Inside the file: ");
			
			while((line = buffereader.readLine()) != null) {
				System.out.println(line);
			}
			buffereader.close();
			
		} catch (IOException e) {
			System.out.println("Error has occured");
		}
	}
	
	//write to a file
	public static void write(String fileName, String newContent) {
		try {
			FileWriter writer = new FileWriter(fileName);
			writer.write(newContent);
			System.out.println("File has been written successfully.");
			writer.close();
		}catch(IOException e) {
			System.out.println("Error has occured");
		}
		
	}
	
	//Append to file
	public static void append(String fileName, String newContent) {
		try {
		FileWriter writer = new FileWriter(fileName,true);
				writer.write(newContent);
				System.out.println("File has been appended successfully.");
				writer.close();
		}catch(IOException e) {
			System.out.println("Error has occured");
		}
		
	}

}
