import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ReadFiles {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		String path="C:\\Users\\kanna\\eclipse-workspace\\webapp\\Abstraction\\src\\data.txt";
		ReadFiles rd=new ReadFiles();
		
		while(true) {
			System.out.println("1.File read");
			System.out.println("2.File Write");
			System.out.println("3.exit");
			
			System.out.println("Enter Your Option:");
			int opt=input.nextInt();
			input.nextLine();
			
			switch(opt) {
			case 1:{
				rd.readFile(path);
				System.out.println();
				break;
			}
			case 2:{
				System.out.println("Enter id:");
				int id=input.nextInt();
				input.nextLine();
				System.out.println("Enter name:");
				String name=input.nextLine();
				System.out.println("Enter age:");
				int age=input.nextInt();
				input.nextLine();
				System.out.println("Enter City:");
				String city=input.nextLine();
				
				rd.writeFile(id,name,age,city,path);
				System.out.println();
				break;
			}
			case 3:{
				System.out.println("Exit Application...");
				System.exit(0);
				break;
			}
			default:{
				System.out.println("Invalid Choice:");
				break;
			}
			}
		}
		
	}

	private void writeFile(int id, String name, int age, String city, String path) {
		try {
			BufferedWriter bw=new BufferedWriter(new FileWriter(path,true));
			bw.newLine();
			String s=""+id+","+name+","+age+","+city+" ";
			bw.write(s);
			bw.close();
			System.out.println("data append successfully");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	private void readFile(String path) {
		try {
			@SuppressWarnings("resource")
			BufferedReader bfr=new BufferedReader(new FileReader(path));
			String line;
			line=bfr.readLine();
			System.out.println( line);
			
			while((line=bfr.readLine())!=null) {
				if (line.trim().isEmpty()) {
	                continue; // skip empty lines
	            }
				
				String[] parts=line.split(",");
				String id=parts[0];
				String name=parts[1];
				String age=parts[2];
				String city=parts[3];
				
				System.out.println(id+"   "+name+"  "+age+"  "+city);
			}
			
		} catch (FileNotFoundException e) {
			System.out.println("File Not Found"+ e);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

}
